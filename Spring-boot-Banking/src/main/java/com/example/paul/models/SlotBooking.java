package com.example.paul.models;

import javax.persistence.*;

@Entity
public class SlotBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Slot slot;

    private String customerName;
    private String accountNumber;
    private String phone;

    private String tokenNumber;

    private String status; // CONFIRMED, CANCELLED, COMPLETED

    public SlotBooking() {}

    public SlotBooking(Slot slot, String customerName, String accountNumber, String phone, String tokenNumber, String status) {
        this.slot = slot;
        this.customerName = customerName;
        this.accountNumber = accountNumber;
        this.phone = phone;
        this.tokenNumber = tokenNumber;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public Slot getSlot() {
        return slot;
    }

    public void setSlot(Slot slot) {
        this.slot = slot;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getTokenNumber() {
        return tokenNumber;
    }

    public void setTokenNumber(String tokenNumber) {
        this.tokenNumber = tokenNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
