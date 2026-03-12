package com.example.bankmanagementdb.service;

import com.example.bankmanagementdb.model.entity.Depositor;
import com.example.bankmanagementdb.repository.DepositorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepositorService {
    private final DepositorRepository depositorRepository;

    // Karmaşık Görev: Müşteriyi Hesaba Bağla (Kural 7)
    public void link(int customerId, int accountId) {
        Depositor d = new Depositor();
        d.setCustomerId(customerId);
        d.setAccountId(accountId);
        depositorRepository.save(d);
        System.out.println("LOG: Customer " + customerId + " linked to Account " + accountId); // Kural 9
    }
}
