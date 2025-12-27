package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.examly.springapp.model.Customer;
import com.examly.springapp.service.CustomerService;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerService service;

    // CREATE
    @PostMapping
    public ResponseEntity<?> add(@RequestBody(required = false) Customer c){
        if(c == null) return ResponseEntity.badRequest().build();
        Customer saved = service.add(c);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<?> getAll(){
        return ResponseEntity.ok(service.getAll());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id){
        Customer c = service.getById(id);
        if(c == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(c);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id,@RequestBody Customer c){
        Customer updated = service.update(id,c);
        if(updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    // DELETE  
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        if(service.delete(id)) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }

    // PAGINATION 
    @GetMapping("/page/{page}/{size}")
    public Page<Customer> paginate(@PathVariable int page,@PathVariable int size){
        Pageable p = PageRequest.of(page,size, Sort.by("customerId").ascending());
        return service.paginate(p);
    }

    //EMAILSEARCH
@GetMapping("/email/{email}")
public ResponseEntity<?> getByEmail(@PathVariable String email){
    Customer c = service.getByEmail(email);
    if(c == null)
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
        .body("Customer not found with email: " + email);
    return ResponseEntity.ok(c);
}

//CREDITSCOREFILTER
@GetMapping("/creditScore/{score}")
public ResponseEntity<?> getByCreditScore(@PathVariable double score){
    List<Customer> list = service.findByCreditScore(score);
    if(list.isEmpty())
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
        .body("No customers found with credit score >= " + score);
    return ResponseEntity.ok(list);
}


}

