package com.example.bankmanagementdb.model.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data // Getter, Setter ve ToString'i otomatik halleder
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String address;
    private String city;
}
