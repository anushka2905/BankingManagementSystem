package com.example.paul.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "account", schema = "online_bank")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sort_code", nullable = false)
    private String sortCode;

    @Column(name = "account_number", nullable = false, unique = true)
    private String accountNumber;

    @Column(name = "current_balance", nullable = false)
    private double currentBalance;

    @Column(name = "bank_name", nullable = false)
    private String bankName;

    @Column(name = "owner_name", nullable = false)
    private String ownerName;

    // ✅ Added fields for Role and Password
    @Column(name = "role", nullable = false)
    private String role = "USER"; // default role for normal accounts

    @Column(name = "password")
    private String password; // optional — used for Spring Security login

    // ✅ Relation with Transaction
    @JsonIgnore
    @OneToMany(mappedBy = "sourceAccount", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Transaction> transactions;

    // ✅ Default constructor (required by JPA)
    protected Account() {}

    // ✅ Constructor used when creating a new account
    public Account(String bankName, String ownerName, String sortCode, String accountNumber, double currentBalance) {
        this.bankName = bankName;
        this.ownerName = ownerName;
        this.sortCode = sortCode;
        this.accountNumber = accountNumber;
        this.currentBalance = currentBalance;
        this.role = "USER"; // default when new account is created
    }

    // ✅ All-args constructor
    public Account(Long id, String sortCode, String accountNumber, double currentBalance, 
                   String bankName, String ownerName, String role, String password) {
        this.id = id;
        this.sortCode = sortCode;
        this.accountNumber = accountNumber;
        this.currentBalance = currentBalance;
        this.bankName = bankName;
        this.ownerName = ownerName;
        this.role = role;
        this.password = password;
    }

    // ✅ Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSortCode() {
        return sortCode;
    }

    public void setSortCode(String sortCode) {
        this.sortCode = sortCode;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getCurrentBalance() {
        return currentBalance;
    }

    public void setCurrentBalance(double currentBalance) {
        this.currentBalance = currentBalance;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    // ✅ New role methods
    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    // ✅ New password methods
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // ✅ For debugging/logging
    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", sortCode='" + sortCode + '\'' +
                ", accountNumber='" + accountNumber + '\'' +
                ", currentBalance=" + currentBalance +
                ", bankName='" + bankName + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}
