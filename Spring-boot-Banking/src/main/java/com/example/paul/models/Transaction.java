package com.example.paul.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transaction", schema = "online_bank")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "source_account_id", nullable = true)
    private Long sourceAccountId;   // FIXED → Long

    @Column(name = "target_account_id", nullable = true)
    private Long targetAccountId;   // FIXED → Long

    @Column(name = "target_owner_name")
    private String targetOwnerName;

    @Column(name = "amount", nullable = false)
    private double amount;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime initiationDate;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime completionDate;

    private String reference;

    private Double latitude;
    private Double longitude;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_account_id", insertable = false, updatable = false)
    private Account sourceAccount;

    public Transaction() {}

    @PrePersist
    public void prePersist() {
        this.initiationDate = LocalDateTime.now();
        this.completionDate = LocalDateTime.now();
    }

    // Getters and Setters
    // --------------------
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getSourceAccountId() { return sourceAccountId; }
    public void setSourceAccountId(Long sourceAccountId) { this.sourceAccountId = sourceAccountId; }

    public Long getTargetAccountId() { return targetAccountId; }
    public void setTargetAccountId(Long targetAccountId) { this.targetAccountId = targetAccountId; }

    public String getTargetOwnerName() { return targetOwnerName; }
    public void setTargetOwnerName(String targetOwnerName) { this.targetOwnerName = targetOwnerName; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public LocalDateTime getInitiationDate() { return initiationDate; }
    public void setInitiationDate(LocalDateTime initiationDate) { this.initiationDate = initiationDate; }

    public LocalDateTime getCompletionDate() { return completionDate; }
    public void setCompletionDate(LocalDateTime completionDate) { this.completionDate = completionDate; }

    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }

    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }

    public Account getSourceAccount() { return sourceAccount; }
    public void setSourceAccount(Account sourceAccount) { this.sourceAccount = sourceAccount; }
}
