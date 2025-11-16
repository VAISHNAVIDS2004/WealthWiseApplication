package com.example.wealthwiseapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class FdCalculatorFragment extends Fragment {

    public FdCalculatorFragment() { }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_fd_calculator, container, false);

        EditText etPrincipal = view.findViewById(R.id.etFDPrincipal);
        EditText etRate = view.findViewById(R.id.etFDRate);
        EditText etTenure = view.findViewById(R.id.etFDTenure);
        Button btnCalculate = view.findViewById(R.id.btnCalculateFD);
        TextView tvResult = view.findViewById(R.id.tvFDResult);

        btnCalculate.setOnClickListener(v -> {
            if(etPrincipal.getText().toString().isEmpty() ||
                    etRate.getText().toString().isEmpty() ||
                    etTenure.getText().toString().isEmpty()) {
                tvResult.setText("Please enter all fields");
                return;
            }

            double principal = Double.parseDouble(etPrincipal.getText().toString());
            double rate = Double.parseDouble(etRate.getText().toString()) / 100;
            double tenure = Double.parseDouble(etTenure.getText().toString());

            double maturity = principal * Math.pow(1 + rate, tenure);

            tvResult.setText("Maturity Amount: ₹" + String.format("%.2f", maturity));
        });

        return view;
    }
}
