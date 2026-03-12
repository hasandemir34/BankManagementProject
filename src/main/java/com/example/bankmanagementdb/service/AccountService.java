package com.example.bankmanagementdb.service;

import com.example.bankmanagementdb.model.dto.AccountDTO;
import com.example.bankmanagementdb.model.entity.Account;
import com.example.bankmanagementdb.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final AccountRepository accountRepository;

    public List<AccountDTO> getAll() {
        return accountRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public AccountDTO save(AccountDTO dto) {
        Account a = new Account();
        a.setBranch(dto.getBranch());
        a.setBalance(dto.getBalance());
        Account saved = accountRepository.save(a);
        System.out.println("LOG: Account created at branch: " + saved.getBranch()); // Kural 9
        return toDTO(saved);
    }

    private AccountDTO toDTO(Account a) {
        AccountDTO dto = new AccountDTO();
        dto.setId(a.getId());
        dto.setBranch(a.getBranch());
        dto.setBalance(a.getBalance());
        return dto;
    }
}