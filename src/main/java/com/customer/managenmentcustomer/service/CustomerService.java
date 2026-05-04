package com.customer.managenmentcustomer.service;

import com.customer.managenmentcustomer.model.Customer;
import com.customer.managenmentcustomer.reposistory.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository repository;

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public Customer getCustomerById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public boolean isEmailExists(String email) {
        return repository.findByEmail(email).isPresent();
    }

    public Customer addCustomer(Customer customer) {
        return repository.save(customer);
    }

    public Customer updateCustomer(Customer customer) {
        return repository.save(customer);
    }

    public void deleteCustomer(Long id) {
        repository.delete(id);
    }

    public List<Customer> search(String keyword) {
        return repository.search(keyword);
    }
}

