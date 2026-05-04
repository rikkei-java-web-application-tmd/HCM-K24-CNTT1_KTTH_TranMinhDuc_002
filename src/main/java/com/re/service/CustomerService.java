package com.re.service;

import com.re.model.Customer;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerService {
    private final List<Customer> customers = new ArrayList<>();
    private long idCounter = 1;

    public List<Customer> searchCustomers(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return customers;
        }
        String lowerKeyword = keyword.toLowerCase();
        return customers.stream()
                .filter(c -> c.getFullName().toLowerCase().contains(lowerKeyword) ||
                        c.getPhone().contains(lowerKeyword))
                .collect(Collectors.toList());
    }

    public void save(Customer customer) {
        if (customer.getId() == null) {
            customer.setId(idCounter++);
            customers.add(customer);
        } else {
            for (int i = 0; i < customers.size(); i++) {
                if (customers.get(i).getId().equals(customer.getId())) {
                    customers.set(i, customer);
                    break;
                }
            }
        }
    }

    public Customer findById(Long id) {
        return customers.stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
    }

    public void delete(Long id) {
        customers.removeIf(c -> c.getId().equals(id));
    }

    public boolean isEmailUnique(String email, Long currentId) {
        return customers.stream().noneMatch(c -> c.getEmail().equalsIgnoreCase(email) && !c.getId().equals(currentId));
    }
}