package com.example.b2.service;

import com.example.b2.model.entity.Customer;
import java.util.Optional;

public interface CustomerService {
    Customer createCustomer(Customer customer);
    Optional<Customer> updateCustomer(Long id, Customer customer);
    Optional<Customer> getCustomerById(Long id);
}