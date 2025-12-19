package com.example.paul.utils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Positive;
import java.util.Objects;

public class WithdrawInput extends AccountInput {

    @Positive
    private double amount;
    

	public WithdrawInput() {}

    public WithdrawInput(String sortCode, String accountNumber, double amount) {
        super(sortCode, accountNumber);
        this.amount = amount;
    }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    @Override
    public String toString() {
        return "WithdrawInput{" +
                "sortCode='" + getSortCode() + '\'' +
                ", accountNumber='" + getAccountNumber() + '\'' +
                ", amount=" + amount +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof WithdrawInput)) return false;
        WithdrawInput that = (WithdrawInput) o;
        return Double.compare(that.amount, amount) == 0 &&
                Objects.equals(getSortCode(), that.getSortCode()) &&
                Objects.equals(getAccountNumber(), that.getAccountNumber());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getSortCode(), getAccountNumber(), amount);
    }
}
