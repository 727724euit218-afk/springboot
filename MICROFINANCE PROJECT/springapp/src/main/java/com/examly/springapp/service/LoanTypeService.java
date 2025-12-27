package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

import com.examly.springapp.model.LoanType;
import com.examly.springapp.repository.LoanTypeRepo;

@Service
public class LoanTypeService {

    @Autowired
    private LoanTypeRepo repo;

    public LoanType add(LoanType t){ return repo.save(t); }

    public List<LoanType> getAll(){ return repo.findAll(); }

    public LoanType getById(Long id){ return repo.findById(id).orElse(null); }

    public LoanType update(Long id, LoanType t){
        LoanType old = repo.findById(id).orElse(null);
        if(old == null) return null;

        old.setTypeName(t.getTypeName());
        old.setDescription(t.getDescription());
        old.setInterestRate(t.getInterestRate());
        return repo.save(old);
    }

    public boolean delete(Long id){
        if(repo.existsById(id)){
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}


