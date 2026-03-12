package com.example.bankmanagementdb.model.dto;
import lombok.Data;

@Data
public class AccountDTO {
    private int id;
    private String branch;
    private double balance;
}
