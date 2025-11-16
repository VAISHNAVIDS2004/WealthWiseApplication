package com.example.wealthwiseapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class SipCalculatorFragment extends Fragment {

    public SipCalculatorFragment() { }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_sip_calculator, container, false);

        EditText etAmount = view.findViewById(R.id.etSIPAmount);
        EditText etRate = view.findViewById(R.id.etSIPRate);
        EditText etTenure = view.findViewById(R.id.etSIPTenure);
        Button btnCalculate = view.findViewById(R.id.btnCalculateSIP);
        TextView tvResult = view.findViewById(R.id.tvSIPResult);

        btnCalculate.setOnClickListener(v -> {
            String amountStr = etAmount.getText().toString();
            String rateStr = etRate.getText().toString();
            String tenureStr = etTenure.getText().toString();

            if(amountStr.isEmpty() || rateStr.isEmpty() || tenureStr.isEmpty()){
                tvResult.setText("Please enter all fields");
                return;
            }

            double amount = Double.parseDouble(amountStr);
            double rate = Double.parseDouble(rateStr)/100;
            int tenure = Integer.parseInt(tenureStr);

            double n = tenure * 12; // months
            double r = rate / 12;   // monthly rate
            double fv = amount * ((Math.pow(1 + r, n) - 1) / r) * (1 + r);

            tvResult.setText("Maturity Amount: ₹" + String.format("%.2f", fv));
        });

        return view;
    }
}
