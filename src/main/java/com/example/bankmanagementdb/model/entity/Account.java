package com.example.bankmanagementdb.model.entity;

import jakarta.persistence.*;

@Entity
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;
    private String branch;
    private double balance;

    // Boş Constructor (Hibernate için şart)
    public Account() {}

    // Getter ve Setter Metodları
    public int getId() { return Id; }
    public void setId(int id) { this.Id = Id; }

    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
}