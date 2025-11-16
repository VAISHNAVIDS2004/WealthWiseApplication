package com.example.wealthwiseapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class EmiCalculatorFragment extends Fragment {

    public EmiCalculatorFragment() { }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_emi_calculator, container, false);

        EditText etLoanAmount = view.findViewById(R.id.etPrincipal);
        EditText etRate = view.findViewById(R.id.etRate);
        EditText etTenure = view.findViewById(R.id.etTenure);
        Button btnCalculate = view.findViewById(R.id.btnCalculateEMI);
        TextView tvResult = view.findViewById(R.id.tvEMIResult);

        btnCalculate.setOnClickListener(v -> {
            if(etLoanAmount.getText().toString().isEmpty() ||
                    etRate.getText().toString().isEmpty() ||
                    etTenure.getText().toString().isEmpty()) {
                tvResult.setText("Please enter all fields");
                return;
            }

            double principal = Double.parseDouble(etLoanAmount.getText().toString());
            double monthlyRate = Double.parseDouble(etRate.getText().toString()) / (12*100);
            int months = Integer.parseInt(etTenure.getText().toString()) * 12;

            double emi = (principal * monthlyRate * Math.pow(1 + monthlyRate, months)) /
                    (Math.pow(1 + monthlyRate, months) - 1);

            tvResult.setText("EMI: ₹" + String.format("%.2f", emi));
        });

        return view;
    }
}
