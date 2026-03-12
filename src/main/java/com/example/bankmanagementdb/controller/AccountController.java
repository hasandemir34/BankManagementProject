package com.example.bankmanagementdb.controller;

import com.example.bankmanagementdb.model.dto.AccountDTO;
import com.example.bankmanagementdb.service.AccountService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/account")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/all")
    public List<AccountDTO> getAll() {
        return accountService.getAll();
    }

    @PostMapping("/add")
    public AccountDTO add(@RequestBody AccountDTO dto) {
        return accountService.save(dto);
    }
}