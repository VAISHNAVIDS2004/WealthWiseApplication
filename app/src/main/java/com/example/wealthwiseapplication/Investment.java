package com.example.wealthwiseapplication;

public class Investment {
    private String id;
    private String type;
    private String name;
    private double amount;
    private String date;
    private boolean alertEnabled;

    public Investment(String id, String type, String name, double amount, String date, boolean alertEnabled) {
        this.id = id;
        this.type = type;
        this.name = name;
        this.amount = amount;
        this.date = date;
        this.alertEnabled = alertEnabled;
    }

    public String getId() { return id; }
    public String getType() { return type; }
    public String getName() { return name; }
    public double getAmount() { return amount; }
    public String getDate() { return date; }
    public boolean isAlertEnabled() { return alertEnabled; }

    public void setType(String type) { this.type = type; }
    public void setName(String name) { this.name = name; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setDate(String date) { this.date = date; }
    public void setAlertEnabled(boolean alertEnabled) { this.alertEnabled = alertEnabled; }
}
