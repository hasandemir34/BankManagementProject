package com.example.bankmanagementdb.model.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data // Getter, Setter ve ToString'i otomatik halleder
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String branch;
    private double balance;
}