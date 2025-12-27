package com.examly.springapp.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

import com.examly.springapp.model.Customer;

@Repository
public interface CustomerRepo extends JpaRepository<Customer, Long> {

    
    Customer findByEmail(String email);

    
    List<Customer> findByCreditScoreGreaterThanEqual(double score);
}

