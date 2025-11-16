package com.example.wealthwiseapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.SharedPreferences;

public class BudgetActivity extends AppCompatActivity {

    EditText editDailyBudget, editMonthlyBudget;
    Button btnSaveBudget;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_budget);

        editDailyBudget = findViewById(R.id.editDailyBudget);
        editMonthlyBudget = findViewById(R.id.editMonthlyBudget);
        btnSaveBudget = findViewById(R.id.btnSaveBudget);

        SharedPreferences prefs = getSharedPreferences("transactions", MODE_PRIVATE);

        // Load saved budget values
        float daily = prefs.getFloat("budget_daily", 0);
        float monthly = prefs.getFloat("budget_monthly", 0);

        if (daily > 0) editDailyBudget.setText(String.valueOf(daily));
        if (monthly > 0) editMonthlyBudget.setText(String.valueOf(monthly));

        btnSaveBudget.setOnClickListener(v -> {
            String dailyStr = editDailyBudget.getText().toString().trim();
            String monthlyStr = editMonthlyBudget.getText().toString().trim();

            if (dailyStr.isEmpty() || monthlyStr.isEmpty()) {
                Toast.makeText(this, "Please enter both daily and monthly budgets", Toast.LENGTH_SHORT).show();
                return;
            }

            float dailyBudget = Float.parseFloat(dailyStr);
            float monthlyBudget = Float.parseFloat(monthlyStr);

            prefs.edit()
                    .putFloat("budget_daily", dailyBudget)
                    .putFloat("budget_monthly", monthlyBudget)
                    .apply();

            Toast.makeText(this, "Budget saved successfully!", Toast.LENGTH_SHORT).show();
            finish(); // Go back to previous screen
        });
    }
}
