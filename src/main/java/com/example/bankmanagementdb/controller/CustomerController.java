package com.example.bankmanagementdb.controller;

import com.example.bankmanagementdb.model.dto.CustomerDTO;
import com.example.bankmanagementdb.service.CustomerService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerService customerService;

    // Manuel Constructor
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/all")
    public List<CustomerDTO> getAll() {
        return customerService.getAll();
    }

    @PostMapping("/add")
    public CustomerDTO add(@RequestBody CustomerDTO dto) {
        return customerService.save(dto);
    }
}
