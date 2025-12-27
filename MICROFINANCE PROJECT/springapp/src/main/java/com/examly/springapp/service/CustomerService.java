package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import com.examly.springapp.model.Customer;
import com.examly.springapp.repository.CustomerRepo;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepo repo;

    // CREATE
    public Customer add(Customer c){
        return repo.save(c);
    }

    // GET ALL
    public List<Customer> getAll(){
        return repo.findAll();
    }

    // GET BY ID
    public Customer getById(Long id){
        return repo.findById(id).orElse(null);
    }

    // UPDATE
    public Customer update(Long id, Customer newData){
        Customer old = repo.findById(id).orElse(null);
        if(old == null) return null;

        old.setCustomerName(newData.getCustomerName());
        old.setEmail(newData.getEmail());
        old.setPhoneNumber(newData.getPhoneNumber());
        old.setAddress(newData.getAddress());
        old.setCreditScore(newData.getCreditScore());

        return repo.save(old);
    }

    // DELETE
    public boolean delete(Long id){
        if(repo.existsById(id)){
            repo.deleteById(id);
            return true;
        }
        return false;
    }

    // PAGINATION 
    public Page<Customer> paginate(Pageable pageable){
        return repo.findAll(pageable);
    }

    
    public Customer getByEmail(String email){
        return repo.findByEmail(email);
    }

    
    public List<Customer> findByCreditScore(double score){
        return repo.findByCreditScoreGreaterThanEqual(score);
    }
}

