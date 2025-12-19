package com.example.paul.utils;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.Positive;

public class TransactionInput {

    private AccountInput sourceAccount;
    private AccountInput targetAccount;

    @Positive
    private double amount;

    private String reference;

    private Double latitude;

    
    private Double longitude;

    public TransactionInput() {}

    public AccountInput getSourceAccount() { return sourceAccount; }
    public void setSourceAccount(AccountInput sourceAccount) { this.sourceAccount = sourceAccount; }

    public AccountInput getTargetAccount() { return targetAccount; }
    public void setTargetAccount(AccountInput targetAccount) { this.targetAccount = targetAccount; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }

    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }

    @Override
    public String toString() {
        return "TransactionInput{" +
                "sourceAccount=" + sourceAccount +
                ", targetAccount=" + targetAccount +
                ", amount=" + amount +
                ", reference='" + reference + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                '}';
    }
}
