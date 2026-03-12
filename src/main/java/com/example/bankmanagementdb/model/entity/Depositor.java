package com.example.bankmanagementdb.model.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data // Getter, Setter ve ToString'i otomatik halleder
public class Depositor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int accountid;
    private int customerid;
}
