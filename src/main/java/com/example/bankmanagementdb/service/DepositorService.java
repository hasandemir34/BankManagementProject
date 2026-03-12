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
    public void link(int CustomerId, int AccountId) {
        Depositor d = new Depositor();
        d.setCustomerId(CustomerId);
        d.setAccountId(AccountId);
        depositorRepository.save(d);
        System.out.println("LOG: Customer " + CustomerId + " linked to Account " + AccountId); // Kural 9
    }
}
