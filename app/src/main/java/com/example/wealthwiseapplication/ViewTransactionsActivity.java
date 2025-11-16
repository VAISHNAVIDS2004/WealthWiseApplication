package com.example.wealthwiseapplication;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class ViewTransactionsActivity extends AppCompatActivity {

    LinearLayout transactionsLayout;
    SharedPreferences sharedPreferences;
    JSONArray jsonArray;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_transactions);

        transactionsLayout = findViewById(R.id.transactionsLayout);
        sharedPreferences = getSharedPreferences("transactions", Context.MODE_PRIVATE);

        loadAllTransactions();
    }

    private void loadAllTransactions() {
        transactionsLayout.removeAllViews();
        String jsonString = sharedPreferences.getString("transactions_list", "[]");

        try {
            jsonArray = new JSONArray(jsonString);

            if (jsonArray.length() == 0) {
                TextView empty = new TextView(this);
                empty.setText("No transactions found.");
                empty.setGravity(Gravity.CENTER);
                empty.setPadding(20, 40, 20, 40);
                transactionsLayout.addView(empty);
                return;
            }

            for (int i = jsonArray.length() - 1; i >= 0; i--) {
                JSONObject obj = jsonArray.getJSONObject(i);
                addTransactionCard(obj, i);
            }

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void addTransactionCard(JSONObject obj, int index) {
        try {
            String title = obj.optString("title", "Unknown");
            String note = obj.optString("note", "");
            double amount = obj.optDouble("amount", 0);
            String type = obj.optString("type", "income");

            // Card layout
            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(30, 30, 30, 30);
            card.setBackgroundResource(android.R.drawable.dialog_holo_light_frame);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 20, 0, 20);
            card.setLayoutParams(params);

            // Title
            TextView titleView = new TextView(this);
            titleView.setText(title);
            titleView.setTextSize(18);
            titleView.setTypeface(null, Typeface.BOLD);
            card.addView(titleView);

            // Note
            if (!note.isEmpty()) {
                TextView noteView = new TextView(this);
                noteView.setText("Note: " + note);
                noteView.setTextSize(14);
                card.addView(noteView);
            }

            // Amount
            TextView amountView = new TextView(this);
            amountView.setText((type.equals("income") ? "+ ₹" : "- ₹") + amount);
            amountView.setTextColor(getResources().getColor(
                    type.equals("income") ? android.R.color.holo_green_dark : android.R.color.holo_red_dark));
            amountView.setTextSize(16);
            amountView.setGravity(Gravity.END);
            card.addView(amountView);

            // Buttons layout
            LinearLayout btnLayout = new LinearLayout(this);
            btnLayout.setOrientation(LinearLayout.HORIZONTAL);
            btnLayout.setGravity(Gravity.END);

            Button btnEdit = new Button(this);
            btnEdit.setText("Edit");
            btnEdit.setOnClickListener(v -> showEditDialog(index));

            Button btnDelete = new Button(this);
            btnDelete.setText("Delete");
            btnDelete.setOnClickListener(v -> confirmDelete(index));

            btnLayout.addView(btnEdit);
            btnLayout.addView(btnDelete);
            card.addView(btnLayout);

            transactionsLayout.addView(card);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showEditDialog(int index) {
        try {
            JSONObject obj = jsonArray.getJSONObject(index);

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Edit Transaction");

            LinearLayout layout = new LinearLayout(this);
            layout.setOrientation(LinearLayout.VERTICAL);
            layout.setPadding(40, 30, 40, 10);

            EditText editTitle = new EditText(this);
            editTitle.setHint("Title");
            editTitle.setText(obj.optString("title", ""));
            layout.addView(editTitle);

            EditText editAmount = new EditText(this);
            editAmount.setHint("Amount");
            editAmount.setInputType(android.text.InputType.TYPE_CLASS_NUMBER | android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL);
            editAmount.setText(String.valueOf(obj.optDouble("amount", 0)));
            layout.addView(editAmount);

            EditText editNote = new EditText(this);
            editNote.setHint("Note");
            editNote.setText(obj.optString("note", ""));
            layout.addView(editNote);

            builder.setView(layout);

            builder.setPositiveButton("Save", (dialog, which) -> {
                try {
                    obj.put("title", editTitle.getText().toString());
                    obj.put("amount", Double.parseDouble(editAmount.getText().toString()));
                    obj.put("note", editNote.getText().toString());

                    jsonArray.put(index, obj);
                    sharedPreferences.edit().putString("transactions_list", jsonArray.toString()).apply();

                    Toast.makeText(this, "Transaction updated!", Toast.LENGTH_SHORT).show();
                    loadAllTransactions();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });

            builder.setNegativeButton("Cancel", null);
            builder.show();

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void confirmDelete(int index) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Transaction")
                .setMessage("Are you sure you want to delete this transaction?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    try {
                        jsonArray.remove(index);
                        sharedPreferences.edit().putString("transactions_list", jsonArray.toString()).apply();
                        Toast.makeText(this, "Transaction deleted", Toast.LENGTH_SHORT).show();
                        loadAllTransactions();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
