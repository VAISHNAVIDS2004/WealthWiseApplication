package com.example.wealthwiseapplication;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

public class AddInvestmentActivity extends AppCompatActivity {

    private Spinner spinnerType;
    private LinearLayout layoutDynamic;
    private Switch switchAlert;
    private Button btnSave;

    private EditText etName, etAmount, etInterestRate, etMaturityDate, etFrequency;
    private String selectedType = "Savings";

    private List<Investment> investmentList;
    private String editInvestmentId = null;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_investment);

        spinnerType = findViewById(R.id.spinnerType);
        layoutDynamic = findViewById(R.id.layoutDynamic);
        switchAlert = findViewById(R.id.switchAlert);
        btnSave = findViewById(R.id.btnSave);

        investmentList = StorageUtils.loadInvestments(this);

        // Check if we're editing an existing investment
        if (getIntent().hasExtra("editInvestmentId")) {
            editInvestmentId = getIntent().getStringExtra("editInvestmentId");
        }

        // Spinner setup
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                new String[]{"Savings", "FD", "SIP", "Lumpsum", "RD"});
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerType.setAdapter(adapter);

        spinnerType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedType = parent.getItemAtPosition(position).toString();
                setupDynamicFields(selectedType);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        btnSave.setOnClickListener(v -> saveInvestment());

        // If editing, pre-fill the form
        if (editInvestmentId != null) {
            loadExistingInvestment();
        }
    }

    private void setupDynamicFields(String type) {
        layoutDynamic.removeAllViews();

        etName = new EditText(this);
        etName.setHint(type + " Name");
        layoutDynamic.addView(etName);

        etAmount = new EditText(this);
        etAmount.setHint("Amount (₹)");
        etAmount.setInputType(android.text.InputType.TYPE_CLASS_NUMBER | android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL);
        layoutDynamic.addView(etAmount);

        // Add extra fields based on type
        switch (type) {
            case "FD":
            case "RD":
                etInterestRate = new EditText(this);
                etInterestRate.setHint("Interest Rate (%)");
                etInterestRate.setInputType(android.text.InputType.TYPE_CLASS_NUMBER | android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL);
                layoutDynamic.addView(etInterestRate);

                etMaturityDate = new EditText(this);
                etMaturityDate.setHint("Maturity Date (dd/MM/yyyy)");
                layoutDynamic.addView(etMaturityDate);
                break;

            case "SIP":
                etFrequency = new EditText(this);
                etFrequency.setHint("Frequency (e.g., Monthly)");
                layoutDynamic.addView(etFrequency);
                break;

            case "Lumpsum":
                etMaturityDate = new EditText(this);
                etMaturityDate.setHint("Investment Date (dd/MM/yyyy)");
                layoutDynamic.addView(etMaturityDate);
                break;

            default:
                // Savings has only name and amount
                break;
        }
    }

    private void loadExistingInvestment() {
        for (Investment inv : investmentList) {
            if (inv.getId().equals(editInvestmentId)) {
                selectedType = inv.getType();
                switchAlert.setChecked(inv.isAlertEnabled());
                spinnerType.setSelection(((ArrayAdapter<String>) spinnerType.getAdapter()).getPosition(selectedType));
                setupDynamicFields(selectedType);
                etName.setText(inv.getName());
                etAmount.setText(String.valueOf(inv.getAmount()));
                break;
            }
        }
    }

    private void saveInvestment() {
        String name = etName.getText().toString().trim();
        String amountStr = etAmount.getText().toString().trim();
        boolean alert = switchAlert.isChecked();

        if (name.isEmpty() || amountStr.isEmpty()) {
            Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double amount = Double.parseDouble(amountStr);
        String date = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());

        if (editInvestmentId != null) {
            // Update existing investment
            for (Investment inv : investmentList) {
                if (inv.getId().equals(editInvestmentId)) {
                    inv.setName(name);
                    inv.setType(selectedType);
                    inv.setAmount(amount);
                    inv.setDate(date);
                    inv.setAlertEnabled(alert);
                    break;
                }
            }
            Toast.makeText(this, "Investment updated", Toast.LENGTH_SHORT).show();
        } else {
            // Add new investment
            String id = UUID.randomUUID().toString();
            Investment inv = new Investment(id, selectedType, name, amount, date, alert);
            investmentList.add(inv);
            Toast.makeText(this, "Investment added successfully", Toast.LENGTH_SHORT).show();
        }

        // Save with your StorageUtils class
        StorageUtils.saveInvestments(this, investmentList);

        // 🔽 Also save as JSON in SharedPreferences for dashboard alert use
        saveInvestmentsAsJSON(investmentList);

        finish();
    }

    private void saveInvestmentsAsJSON(List<Investment> investments) {
        JSONArray jsonArray = new JSONArray();

        for (Investment inv : investments) {
            try {
                JSONObject obj = new JSONObject();
                obj.put("id", inv.getId());
                obj.put("name", inv.getName());
                obj.put("category", inv.getType());
                obj.put("amount", inv.getAmount());
                obj.put("date", inv.getDate());
                obj.put("alertEnabled", inv.isAlertEnabled());
                jsonArray.put(obj);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        SharedPreferences prefs = getSharedPreferences("Investments", MODE_PRIVATE);
        prefs.edit().putString("investment_list", jsonArray.toString()).apply();
    }
}
