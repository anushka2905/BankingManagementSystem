package com.example.paul.utils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Positive;
import java.util.Objects;

public class DepositInput {

    @NotBlank
    private String targetAccountNo;
    
    @NotBlank
    private String sortCode;

    @Positive
    private double amount;

    public DepositInput() {}

    public String getTargetAccountNo() { return targetAccountNo; }
    public void setTargetAccountNo(String targetAccountNo) { this.targetAccountNo = targetAccountNo; }

    public double getAmount() { return amount; }
    public String getSortCode() {
		return sortCode;
	}

	public void setSortCode(String sortCode) {
		this.sortCode = sortCode;
	}

	public void setAmount(double amount) { this.amount = amount; }

    @Override
    public String toString() {
        return "DepositInput{" +
                "targetAccountNo='" + targetAccountNo + '\'' +
                ", amount=" + amount +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DepositInput)) return false;
        DepositInput that = (DepositInput) o;
        return Double.compare(that.amount, amount) == 0 &&
                Objects.equals(targetAccountNo, that.targetAccountNo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(targetAccountNo, amount);
    }
}
