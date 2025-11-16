package com.example.wealthwiseapplication;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class InvestmentActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private InvestmentAdapter adapter;
    private List<Investment> investments;
    private Button btnAddInvestment;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_investment);

        recyclerView = findViewById(R.id.recyclerViewInvestments);
        btnAddInvestment = findViewById(R.id.btnAddInvestment);

        investments = StorageUtils.loadInvestments(this);

        adapter = new InvestmentAdapter(investments, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnAddInvestment.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddInvestmentActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        investments = StorageUtils.loadInvestments(this);
        adapter.updateList(investments);
    }
}
