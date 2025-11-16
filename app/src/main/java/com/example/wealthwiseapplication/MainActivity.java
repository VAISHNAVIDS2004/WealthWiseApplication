/*package com.example.wealthwiseapplication;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.lang.reflect.Type;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    DrawerLayout drawerLayout;
    NavigationView navigationView;
    ActionBarDrawerToggle toggle;
    Toolbar toolbar;

    TextView textBalance, textIncome, textExpense;
    FloatingActionButton btnAddIncome, btnAddExpense;
    LinearLayout recentTransactionsLayout, investmentAlertsLayout;

    double totalIncome = 0;
    double totalExpense = 0;
    SharedPreferences transactionPrefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Toolbar setup
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Drawer setup
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigation_view);
        toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar,
                R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Initialize views
        textBalance = findViewById(R.id.textBalance);
        textIncome = findViewById(R.id.textIncome);
        textExpense = findViewById(R.id.textExpense);
        btnAddIncome = findViewById(R.id.btnAddIncome);
        btnAddExpense = findViewById(R.id.btnAddExpense);
        recentTransactionsLayout = findViewById(R.id.recentTransactionsLayout);
        investmentAlertsLayout = findViewById(R.id.investmentAlertsLayout);

        // SharedPrefs + helper
        transactionPrefs = getSharedPreferences("transactions", Context.MODE_PRIVATE);

        // Load data
        loadTransactions();

        // Navigation menu actions
        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_transactions) {
                startActivity(new Intent(MainActivity.this, ViewTransactionsActivity.class));
            } else if (id == R.id.nav_budget) {
                startActivity(new Intent(MainActivity.this, BudgetActivity.class));
            } else if (id == R.id.nav_investments) {
                startActivity(new Intent(MainActivity.this, InvestmentActivity.class));
            } else if (id == R.id.nav_calculator) {
                startActivity(new Intent(MainActivity.this, CalculatorActivity.class));
            }
            drawerLayout.closeDrawers();
            return true;
        });

        // Floating buttons
        btnAddIncome.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, AddTransactionActivity.class);
            i.putExtra("type", "income");
            startActivity(i);
        });

        btnAddExpense.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, AddTransactionActivity.class);
            i.putExtra("type", "expense");
            startActivity(i);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTransactions();
    }

    // ---- Load Transactions ---- //
    private void loadTransactions() {
        recentTransactionsLayout.removeAllViews();
        totalIncome = 0;
        totalExpense = 0;

        String jsonString = transactionPrefs.getString("transactions_list", "[]");
        try {
            JSONArray jsonArray = new JSONArray(jsonString);

            for (int i = jsonArray.length() - 1; i >= 0; i--) {
                JSONObject obj = jsonArray.getJSONObject(i);
                String title = obj.getString("title");
                double amount = obj.getDouble("amount");
                String type = obj.getString("type");

                if (type.equals("income")) totalIncome += amount;
                else totalExpense += amount;

                // Create row layout
                LinearLayout row = new LinearLayout(this);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setPadding(20, 20, 20, 20);
                row.setBackgroundResource(android.R.drawable.dialog_holo_light_frame);

                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
                params.setMargins(0, 10, 0, 10);
                row.setLayoutParams(params);

                // Title
                TextView left = new TextView(this);
                left.setText(title);
                left.setTextSize(16);
                left.setLayoutParams(new LinearLayout.LayoutParams(0,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

                // Amount
                TextView right = new TextView(this);
                right.setText((type.equals("income") ? "+" : "-") + "₹" + amount);
                right.setTextSize(16);
                right.setGravity(Gravity.END);
                right.setTextColor(getResources().getColor(
                        type.equals("income") ? android.R.color.holo_green_dark : android.R.color.holo_red_dark));

                row.addView(left);
                row.addView(right);
                recentTransactionsLayout.addView(row);
            }

        } catch (JSONException e) {
            e.printStackTrace();
        }

        updateSummary();
    }

    private void updateSummary() {
        double balance = totalIncome - totalExpense;
        textBalance.setText("₹" + balance);
        textIncome.setText("Income: ₹" + totalIncome);
        textExpense.setText("Expense: ₹" + totalExpense);
    }

}*/
/*package com.example.wealthwiseapplication;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    DrawerLayout drawerLayout;
    NavigationView navigationView;
    ActionBarDrawerToggle toggle;
    Toolbar toolbar;

    TextView textBalance, textIncome, textExpense;
    FloatingActionButton btnAddIncome, btnAddExpense;
    LinearLayout recentTransactionsLayout, investmentAlertsLayout;

    double totalIncome = 0;
    double totalExpense = 0;
    SharedPreferences transactionPrefs, investmentPrefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Toolbar setup
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Drawer setup
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigation_view);
        toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar,
                R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Initialize views
        textBalance = findViewById(R.id.textBalance);
        textIncome = findViewById(R.id.textIncome);
        textExpense = findViewById(R.id.textExpense);
        btnAddIncome = findViewById(R.id.btnAddIncome);
        btnAddExpense = findViewById(R.id.btnAddExpense);
        recentTransactionsLayout = findViewById(R.id.recentTransactionsLayout);
        investmentAlertsLayout = findViewById(R.id.investmentAlertsLayout);

        // SharedPrefs
        transactionPrefs = getSharedPreferences("transactions", Context.MODE_PRIVATE);
        investmentPrefs = getSharedPreferences("investments", Context.MODE_PRIVATE);

        // Load data
        loadTransactions();
        loadInvestmentAlerts();

        // Navigation menu actions
        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_transactions) {
                startActivity(new Intent(MainActivity.this, ViewTransactionsActivity.class));
            } else if (id == R.id.nav_budget) {
                startActivity(new Intent(MainActivity.this, BudgetActivity.class));
            } else if (id == R.id.nav_investments) {
                startActivity(new Intent(MainActivity.this, InvestmentActivity.class));
            } else if (id == R.id.nav_calculator) {
                startActivity(new Intent(MainActivity.this, CalculatorActivity.class));
            }
            drawerLayout.closeDrawers();
            return true;
        });

        // Floating buttons
        btnAddIncome.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, AddTransactionActivity.class);
            i.putExtra("type", "income");
            startActivity(i);
        });

        btnAddExpense.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, AddTransactionActivity.class);
            i.putExtra("type", "expense");
            startActivity(i);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTransactions();
        loadInvestmentAlerts();
    }

    // ---- Load Transactions ---- //
    private void loadTransactions() {
        recentTransactionsLayout.removeAllViews();
        totalIncome = 0;
        totalExpense = 0;

        String jsonString = transactionPrefs.getString("transactions_list", "[]");
        try {
            JSONArray jsonArray = new JSONArray(jsonString);

            for (int i = jsonArray.length() - 1; i >= 0; i--) {
                JSONObject obj = jsonArray.getJSONObject(i);
                String title = obj.getString("title");
                double amount = obj.getDouble("amount");
                String type = obj.getString("type");

                if (type.equals("income")) totalIncome += amount;
                else totalExpense += amount;

                // Create row layout
                LinearLayout row = new LinearLayout(this);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setPadding(20, 20, 20, 20);
                row.setBackgroundResource(android.R.drawable.dialog_holo_light_frame);

                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
                params.setMargins(0, 10, 0, 10);
                row.setLayoutParams(params);

                // Title
                TextView left = new TextView(this);
                left.setText(title);
                left.setTextSize(16);
                left.setLayoutParams(new LinearLayout.LayoutParams(0,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

                // Amount
                TextView right = new TextView(this);
                right.setText((type.equals("income") ? "+" : "-") + "₹" + amount);
                right.setTextSize(16);
                right.setGravity(Gravity.END);
                right.setTextColor(getResources().getColor(
                        type.equals("income") ? android.R.color.holo_green_dark : android.R.color.holo_red_dark));

                row.addView(left);
                row.addView(right);
                recentTransactionsLayout.addView(row);
            }

        } catch (JSONException e) {
            e.printStackTrace();
        }

        updateSummary();
    }

    // ---- Load Investment Alerts ---- //
    private void loadInvestmentAlerts() {
        LinearLayout investmentAlertsLayout = findViewById(R.id.investmentAlertsLayout);
        investmentAlertsLayout.removeAllViews(); // Clear previous alerts

        SharedPreferences prefs = getSharedPreferences("Investments", MODE_PRIVATE);
        String json = prefs.getString("investment_list", "[]");

        try {
            JSONArray investmentsArray = new JSONArray(json);
            for (int i = 0; i < investmentsArray.length(); i++) {
                JSONObject obj = investmentsArray.getJSONObject(i);

                boolean alertEnabled = obj.optBoolean("alertEnabled", false);
                if (alertEnabled) {
                    String name = obj.optString("name", "Unnamed Investment");
                    String category = obj.optString("category", "Unknown");
                    String amount = obj.optString("amount", "0");
                    String date = obj.optString("date", "");

                    // Create a card or simple view for alert display
                    TextView alertView = new TextView(this);
                    alertView.setText("⚠️ " + category + " - " + name + " (₹" + amount + ")");
                    alertView.setPadding(16, 12, 16, 12);
                    alertView.setTextSize(16);
                    alertView.setBackgroundResource(android.R.drawable.dialog_holo_light_frame);
                    alertView.setTextColor(getResources().getColor(android.R.color.black));

                    investmentAlertsLayout.addView(alertView);
                }
            }

            if (investmentAlertsLayout.getChildCount() == 0) {
                TextView emptyView = new TextView(this);
                emptyView.setText("No active investment alerts.");
                emptyView.setTextColor(getResources().getColor(android.R.color.darker_gray));
                emptyView.setPadding(16, 8, 16, 8);
                investmentAlertsLayout.addView(emptyView);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void updateSummary() {
        double balance = totalIncome - totalExpense;
        textBalance.setText("₹" + balance);
        textIncome.setText("Income: ₹" + totalIncome);
        textExpense.setText("Expense: ₹" + totalExpense);
    }
}*/
package com.example.wealthwiseapplication;

import android.content.Context;
import android.content.DialogInterface; // 🔹 for AlertDialog
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog; // 🔹 Added
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    DrawerLayout drawerLayout;
    NavigationView navigationView;
    ActionBarDrawerToggle toggle;
    Toolbar toolbar;

    TextView textBalance, textIncome, textExpense;
    FloatingActionButton btnAddIncome, btnAddExpense;
    LinearLayout recentTransactionsLayout, investmentAlertsLayout;

    double totalIncome = 0;
    double totalExpense = 0;
    SharedPreferences transactionPrefs, investmentPrefs;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigation_view);
        toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar,
                R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        textBalance = findViewById(R.id.textBalance);
        textIncome = findViewById(R.id.textIncome);
        textExpense = findViewById(R.id.textExpense);
        btnAddIncome = findViewById(R.id.btnAddIncome);
        btnAddExpense = findViewById(R.id.btnAddExpense);
        recentTransactionsLayout = findViewById(R.id.recentTransactionsLayout);
        investmentAlertsLayout = findViewById(R.id.investmentAlertsLayout);

        transactionPrefs = getSharedPreferences("transactions", Context.MODE_PRIVATE);
        investmentPrefs = getSharedPreferences("investments", Context.MODE_PRIVATE);

        loadTransactions();
        loadInvestmentAlerts();

        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_transactions) {
                startActivity(new Intent(MainActivity.this, ViewTransactionsActivity.class));
            } else if (id == R.id.nav_budget) {
                startActivity(new Intent(MainActivity.this, BudgetActivity.class)); // ✅ already correct
            } else if (id == R.id.nav_investments) {
                startActivity(new Intent(MainActivity.this, InvestmentActivity.class));
            } else if (id == R.id.nav_calculator) {
                startActivity(new Intent(MainActivity.this, CalculatorActivity.class));
            } else if (id == R.id.nav_logout) {
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Logout")
                        .setMessage("Are you sure you want to log out?")
                        .setPositiveButton("Yes", (dialog, which) -> {
                            // Clear login session
                            SharedPreferences prefs = getSharedPreferences("UserSession", MODE_PRIVATE);
                            prefs.edit().clear().apply();

                            // Go back to login screen
                            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            startActivity(intent);
                            finish();
                        })
                        .setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss())
                        .show();
            }
            drawerLayout.closeDrawers();
            return true;
        });

        btnAddIncome.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, AddTransactionActivity.class);
            i.putExtra("type", "income");
            startActivity(i);
        });

        btnAddExpense.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, AddTransactionActivity.class);
            i.putExtra("type", "expense");
            startActivity(i);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTransactions();
        loadInvestmentAlerts();
    }

    private void loadTransactions() {
        recentTransactionsLayout.removeAllViews();
        totalIncome = 0;
        totalExpense = 0;

        String jsonString = transactionPrefs.getString("transactions_list", "[]");
        try {
            JSONArray jsonArray = new JSONArray(jsonString);

            for (int i = jsonArray.length() - 1; i >= 0; i--) {
                JSONObject obj = jsonArray.getJSONObject(i);
                String title = obj.getString("title");
                double amount = obj.getDouble("amount");
                String type = obj.getString("type");

                if (type.equals("income")) totalIncome += amount;
                else totalExpense += amount;

                LinearLayout row = new LinearLayout(this);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setPadding(20, 20, 20, 20);
                row.setBackgroundResource(android.R.drawable.dialog_holo_light_frame);

                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
                params.setMargins(0, 10, 0, 10);
                row.setLayoutParams(params);

                TextView left = new TextView(this);
                left.setText(title);
                left.setTextSize(16);
                left.setLayoutParams(new LinearLayout.LayoutParams(0,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

                TextView right = new TextView(this);
                right.setText((type.equals("income") ? "+" : "-") + "₹" + amount);
                right.setTextSize(16);
                right.setGravity(Gravity.END);
                right.setTextColor(getResources().getColor(
                        type.equals("income") ? android.R.color.holo_green_dark : android.R.color.holo_red_dark));

                row.addView(left);
                row.addView(right);
                recentTransactionsLayout.addView(row);
            }

        } catch (JSONException e) {
            e.printStackTrace();
        }

        updateSummary();
        checkBudgetExceeded(); // 🔹 Added after calculating totals
    }

    // 🔹 Check if expense exceeds daily or monthly budget
    private void checkBudgetExceeded() {
        SharedPreferences prefs = getSharedPreferences("transactions", MODE_PRIVATE);
        float dailyLimit = prefs.getFloat("budget_daily", 0);
        float monthlyLimit = prefs.getFloat("budget_monthly", 0);

        if (dailyLimit == 0 && monthlyLimit == 0) return;

        boolean exceeded = false;
        String msg = "";

        if (totalExpense > dailyLimit && dailyLimit > 0) {
            exceeded = true;
            msg += "⚠️ Daily budget exceeded!\nSpent ₹" + totalExpense + " / Limit ₹" + dailyLimit + "\n\n";
        }

        if (totalExpense > monthlyLimit && monthlyLimit > 0) {
            exceeded = true;
            msg += "⚠️ Monthly budget exceeded!\nSpent ₹" + totalExpense + " / Limit ₹" + monthlyLimit;
        }

        if (exceeded) {
            new AlertDialog.Builder(this)
                    .setTitle("Budget Alert 🚨")
                    .setMessage(msg)
                    .setCancelable(false)
                    .setPositiveButton("View Report", (dialog, which) -> {
                        startActivity(new Intent(MainActivity.this, ViewTransactionsActivity.class));
                    })
                    .setNegativeButton("Ignore", (dialog, which) -> dialog.dismiss())
                    .show();
        }
    }

    private void loadInvestmentAlerts() {
        LinearLayout investmentAlertsLayout = findViewById(R.id.investmentAlertsLayout);
        investmentAlertsLayout.removeAllViews();

        SharedPreferences prefs = getSharedPreferences("Investments", MODE_PRIVATE);
        String json = prefs.getString("investment_list", "[]");

        try {
            JSONArray investmentsArray = new JSONArray(json);
            for (int i = 0; i < investmentsArray.length(); i++) {
                JSONObject obj = investmentsArray.getJSONObject(i);
                boolean alertEnabled = obj.optBoolean("alertEnabled", false);

                if (alertEnabled) {
                    String name = obj.optString("name", "Unnamed Investment");
                    String category = obj.optString("category", "Unknown");
                    String amount = obj.optString("amount", "0");

                    TextView alertView = new TextView(this);
                    alertView.setText("⚠️ " + category + " - " + name + " (₹" + amount + ")");
                    alertView.setPadding(16, 12, 16, 12);
                    alertView.setTextSize(16);
                    alertView.setBackgroundResource(android.R.drawable.dialog_holo_light_frame);
                    alertView.setTextColor(getResources().getColor(android.R.color.black));

                    investmentAlertsLayout.addView(alertView);
                }
            }

            if (investmentAlertsLayout.getChildCount() == 0) {
                TextView emptyView = new TextView(this);
                emptyView.setText("No active investment alerts.");
                emptyView.setTextColor(getResources().getColor(android.R.color.darker_gray));
                emptyView.setPadding(16, 8, 16, 8);
                investmentAlertsLayout.addView(emptyView);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateSummary() {
        double balance = totalIncome - totalExpense;
        textBalance.setText("₹" + balance);
        textIncome.setText("Income: ₹" + totalIncome);
        textExpense.setText("Expense: ₹" + totalExpense);
    }
}


