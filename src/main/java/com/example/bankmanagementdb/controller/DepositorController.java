package com.example.bankmanagementdb.controller;

import com.example.bankmanagementdb.service.DepositorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/depositor")
public class DepositorController {

    private final DepositorService depositorService;

    // Manuel Constructor (Hata almamak için)
    public DepositorController(DepositorService depositorService) {
        this.depositorService = depositorService;
    }

    // Bir müşteriyi bir hesaba bağlamak için (Örn: Customer 1, Account 5'e sahip olsun)
    @PostMapping("/link")
    public String linkCustomerAndAccount(@RequestParam int customerId, @RequestParam int accountId) {
        depositorService.link(customerId, accountId);
        return "Customer " + customerId + " and Account " + accountId + " successfully linked!";
    }
}