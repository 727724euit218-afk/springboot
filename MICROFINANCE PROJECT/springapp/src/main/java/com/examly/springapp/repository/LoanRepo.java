package com.examly.springapp.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

import com.examly.springapp.model.Loan;

@Repository
public interface LoanRepo extends JpaRepository<Loan,Long>{

    
    List<Loan> findByStatusIgnoreCase(String status);
}


