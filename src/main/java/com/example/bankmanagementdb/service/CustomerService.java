package com.example.bankmanagementdb.service;
import com.example.bankmanagementdb.model.dto.CustomerDTO;
import com.example.bankmanagementdb.model.entity.Customer;
import com.example.bankmanagementdb.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;

    public List<CustomerDTO> getAll() {
        return customerRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public CustomerDTO save(CustomerDTO dto) {
        Customer c = new Customer();
        c.setName(dto.getName());
        c.setAddress(dto.getAddress());
        c.setCity(dto.getCity());
        Customer saved = customerRepository.save(c);
        System.out.println("LOG: Customer created with ID: " + saved.getId()); // Kural 9
        return toDTO(saved);
    }

    private CustomerDTO toDTO(Customer c) {
        CustomerDTO dto = new CustomerDTO();
        dto.setId(c.getId());
        dto.setName(c.getName());
        dto.setAddress(c.getAddress());
        dto.setCity(c.getCity());
        return dto;
    }
}
