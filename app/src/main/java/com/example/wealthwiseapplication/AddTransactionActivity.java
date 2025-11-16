package com.example.wealthwiseapplication;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import android.view.View;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONException;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AddTransactionActivity extends AppCompatActivity {

    EditText editAmount, editNote, editCategory;
    Spinner spinnerCategory;
    Button btnSave;
    String type = "income"; // "income" or "expense"

    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_transaction);

        editAmount = findViewById(R.id.editAmount);
        editNote = findViewById(R.id.editNote);
        editCategory = findViewById(R.id.editCategory);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        btnSave = findViewById(R.id.btnSave);

        sharedPreferences = getSharedPreferences("transactions", Context.MODE_PRIVATE);

        // Get type from intent (+ / -)
        if (getIntent().hasExtra("type")) {
            type = getIntent().getStringExtra("type");
        }

        // Spinner categories
        String[] categories = {"Salary", "Freelance", "Part-time", "Other"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        // Show/Hide Spinner/EditText based on type
        if (type.equals("income")) {
            spinnerCategory.setVisibility(View.VISIBLE);
            editCategory.setVisibility(View.GONE);
        } else { // expense
            spinnerCategory.setVisibility(View.GONE);
            editCategory.setVisibility(View.VISIBLE);
        }

        btnSave.setOnClickListener(v -> {
            String amountStr = editAmount.getText().toString();
            String note = editNote.getText().toString();
            String category;

            if (amountStr.isEmpty()) {
                Toast.makeText(this, "Enter amount", Toast.LENGTH_SHORT).show();
                return;
            }

            if (type.equals("income")) {
                category = spinnerCategory.getSelectedItem().toString();
            } else {
                category = editCategory.getText().toString();
                if (category.isEmpty()) {
                    Toast.makeText(this, "Enter category", Toast.LENGTH_SHORT).show();
                    return;
                }
            }

            double amount = Double.parseDouble(amountStr);

            saveTransaction(category, amount, type, note);
        });
    }

    private void saveTransaction(String title, double amount, String type, String note) {
        try {
            String jsonString = sharedPreferences.getString("transactions_list", "[]");
            JSONArray jsonArray = new JSONArray(jsonString);

            JSONObject obj = new JSONObject();
            obj.put("title", title);
            obj.put("amount", amount);
            obj.put("type", type);
            obj.put("note", note);
            obj.put("date", new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date()));

            jsonArray.put(obj);
            sharedPreferences.edit().putString("transactions_list", jsonArray.toString()).apply();

            Toast.makeText(this, "Transaction saved!", Toast.LENGTH_SHORT).show();

            if (type.equals("expense")) {
                checkBudgetExceeded();
            }

            finish(); // return to MainActivity

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void checkBudgetExceeded() {
        double totalExpenseToday = 0;
        double totalExpenseMonth = 0;

        double dailyBudget = sharedPreferences.getFloat("budget_daily", 0);
        double monthlyBudget = sharedPreferences.getFloat("budget_monthly", 0);

        String jsonString = sharedPreferences.getString("transactions_list", "[]");
        try {
            JSONArray jsonArray = new JSONArray(jsonString);

            String today = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
            String currentMonth = new SimpleDateFormat("MM/yyyy", Locale.getDefault()).format(new Date());

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                if (obj.getString("type").equals("expense")) {
                    double amt = obj.getDouble("amount");
                    String date = obj.getString("date");

                    if (date.equals(today)) totalExpenseToday += amt;
                    if (date.endsWith(currentMonth)) totalExpenseMonth += amt;
                }
            }

        } catch (JSONException e) {
            e.printStackTrace();
        }

        if ((dailyBudget > 0 && totalExpenseToday > dailyBudget) ||
                (monthlyBudget > 0 && totalExpenseMonth > monthlyBudget)) {
            showBudgetExceededDialog();
        }
    }

    private void showBudgetExceededDialog() {
        new AlertDialog.Builder(this)
                .setTitle("⚠️ Budget Exceeded!")
                .setMessage("Your expenses have crossed the set budget limit.\nWould you like to view the expense report?")
                .setCancelable(false)
                .setPositiveButton("View Report", (dialog, which) -> {
                    // TODO: Launch report screen when implemented
                    Toast.makeText(this, "Opening Report...", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Ignore", (dialog, which) -> dialog.dismiss())
                .show();
    }
}
