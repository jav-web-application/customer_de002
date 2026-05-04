package com.customer.managenmentcustomer.reposistory;

import com.customer.managenmentcustomer.model.Customer;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
public class CustomerRepository {
    private final Map<Long, Customer> customers = new HashMap<>();
    private long currentId = 1;

    public List<Customer> findAll() {
        return new ArrayList<>(customers.values());
    }

    public Optional<Customer> findById(Long id) {
        return Optional.ofNullable(customers.get(id));
    }

    public Optional<Customer> findByEmail(String email) {
        return customers.values().stream()
                .filter(c -> c.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    public Customer save(Customer customer) {
        if (customer.getId() == null) {
            customer.setId(currentId++);
        }
        customers.put(customer.getId(), customer);
        return customer;
    }

    public void delete(Long id) {
        customers.remove(id);
    }

    public List<Customer> search(String keyword) {
        String lower = keyword.toLowerCase();
        return customers.values().stream()
                .filter(c -> c.getFullName().toLowerCase().contains(lower)
                        || c.getPhone().toLowerCase().contains(lower))
                .collect(Collectors.toList());
    }
}

