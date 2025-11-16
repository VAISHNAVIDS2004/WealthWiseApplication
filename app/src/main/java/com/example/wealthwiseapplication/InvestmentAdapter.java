package com.example.wealthwiseapplication;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class InvestmentAdapter extends RecyclerView.Adapter<InvestmentAdapter.ViewHolder> {

    private List<Investment> investmentList;
    private Context context;

    public InvestmentAdapter(List<Investment> investmentList, Context context) {
        this.investmentList = investmentList;
        this.context = context;
    }

    public void updateList(List<Investment> newList) {
        this.investmentList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_investment, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Investment inv = investmentList.get(position);
        holder.tvInvName.setText(inv.getName());
        holder.tvInvType.setText("Type: " + inv.getType());
        holder.tvInvAmount.setText("₹ " + inv.getAmount());
        holder.tvInvDate.setText("Date: " + inv.getDate());

        holder.btnDelete.setOnClickListener(v -> {
            investmentList.remove(position);
            StorageUtils.saveInvestments(context, investmentList);
            notifyDataSetChanged();
        });

        holder.btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(context, AddInvestmentActivity.class);
            intent.putExtra("editInvestmentId", inv.getId());
            context.startActivity(intent);
        });

        holder.btnView.setOnClickListener(v -> new AlertDialog.Builder(context)
                .setTitle(inv.getName())
                .setMessage("Type: " + inv.getType() +
                        "\nAmount: ₹" + inv.getAmount() +
                        "\nDate: " + inv.getDate() +
                        "\nAlert: " + (inv.isAlertEnabled() ? "Enabled" : "Disabled"))
                .setPositiveButton("OK", null)
                .show());
    }

    @Override
    public int getItemCount() {
        return investmentList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvInvName, tvInvType, tvInvAmount, tvInvDate;
        Button btnEdit, btnDelete, btnView;

        ViewHolder(View itemView) {
            super(itemView);
            tvInvName = itemView.findViewById(R.id.tvInvName);
            tvInvType = itemView.findViewById(R.id.tvInvType);
            tvInvAmount = itemView.findViewById(R.id.tvInvAmount);
            tvInvDate = itemView.findViewById(R.id.tvInvDate);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
            btnView = itemView.findViewById(R.id.btnView);
        }
    }
}
