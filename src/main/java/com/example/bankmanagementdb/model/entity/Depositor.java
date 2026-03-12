package com.example.bankmanagementdb.model.entity;

import jakarta.persistence.*;
@Entity
public class Depositor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;
    private int AccountId;
    private int CustomerId;

    public Depositor() {}

    public int getId() { return Id; }
    public void setId(int id) { this.Id = id; }

    public int getAccountid() { return AccountId; }
    public void setAccountId(int AccountId) { this.AccountId = AccountId; }

    public int getCustomerid() { return CustomerId; }
    public void setCustomerId(int CustomerId) { this.CustomerId = CustomerId; }
}