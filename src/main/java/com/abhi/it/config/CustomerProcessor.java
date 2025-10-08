package com.abhi.it.config;

import org.springframework.batch.item.ItemProcessor;

import com.abhi.it.entity.Customer;

public class CustomerProcessor implements ItemProcessor<Customer, Customer> {
    
    @Override
    public Customer process(Customer customer) throws Exception {
        System.out.println("Processing: " + customer.getFirst_Name() + " " + customer.getLast_Name());
        
        // Yahan aap data transformation/validation kar sakte hain
        // Example: Email lowercase mein convert karna
        if (customer.getEmail() != null) {
            customer.setEmail(customer.getEmail().toLowerCase());
        }
        
        return customer;
    }
}