package com.example.silentdisco.controller;



import com.example.silentdisco.model1.customer;
import com.example.silentdisco.repostory.CustomerRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin // allows frontend (different port) to call this
public class CustomerController {

    private final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping
    public List<customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @PostMapping
    public customer createCustomer(@RequestBody customer c) {
        return customerRepository.save(c);
    }
}
