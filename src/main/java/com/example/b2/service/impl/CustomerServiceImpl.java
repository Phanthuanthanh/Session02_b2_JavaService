package com.example.b2.service.impl;

import com.example.b2.model.entity.Customer;
import com.example.b2.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CustomerServiceImpl implements CustomerService {
    private final List<Customer> customers = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @Override
    public Customer createCustomer(Customer customer) {
        customer.setId(nextId.getAndIncrement());
        customers.add(customer);
        return customer;
    }

    @Override
    public Optional<Customer> updateCustomer(Long id, Customer customer) {
        Optional<Customer> existingCustomer = customers.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();

        if (existingCustomer.isPresent()) {
            Customer c = existingCustomer.get();
            c.setName(customer.getName());
            c.setEmail(customer.getEmail());
            return Optional.of(c);
        }
        return Optional.empty();
    }

    @Override
    public Optional<Customer> getCustomerById(Long id) {
        return customers.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }
}