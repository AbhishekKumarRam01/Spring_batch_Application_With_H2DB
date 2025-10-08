package com.abhi.it.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.abhi.it.entity.Customer;

@Repository
public interface CustomerRepo extends JpaRepository<Customer, String> {
}