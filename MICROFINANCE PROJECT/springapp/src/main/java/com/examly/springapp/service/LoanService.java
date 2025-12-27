package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

import com.examly.springapp.model.Loan;
import com.examly.springapp.repository.LoanRepo;

@Service
public class LoanService {

    @Autowired
    private LoanRepo loanRepo;

    public Loan add(Loan loan){ return loanRepo.save(loan); }
    public List<Loan> all(){ return loanRepo.findAll(); }
    public Loan get(Long id){ return loanRepo.findById(id).orElse(null); }

    public Loan update(Long id, Loan loan){
        Loan old = loanRepo.findById(id).orElse(null);
        if(old == null) return null;

        old.setLoanAmount(loan.getLoanAmount());
        old.setInterestRate(loan.getInterestRate());
        old.setTenureMonths(loan.getTenureMonths());
        old.setStatus(loan.getStatus());
        old.setCustomer(loan.getCustomer());
        old.setLoanType(loan.getLoanType());

        return loanRepo.save(old);
    }

    public boolean delete(Long id){
        if(loanRepo.existsById(id)){
            loanRepo.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Loan> findByStatus(String status){
        return loanRepo.findByStatusIgnoreCase(status);
    }
}



