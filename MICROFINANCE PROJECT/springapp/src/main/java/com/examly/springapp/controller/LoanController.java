package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import com.examly.springapp.model.Loan;
import com.examly.springapp.service.LoanService;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    @Autowired
    private LoanService service;

    @PostMapping
    public ResponseEntity<?> add(@RequestBody Loan loan){
        return new ResponseEntity<>(service.add(loan), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Loan>> all(){
        return ResponseEntity.ok(service.all());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id){
        Loan l = service.get(id);
        if(l == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(l);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Loan loan){
        Loan updated = service.update(id, loan);
        if(updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<?> getByStatus(@PathVariable String status){
        List<Loan> list = service.findByStatus(status);
        if(list.isEmpty()){
            return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .body("No loans found with status: " + status);
        }
        return ResponseEntity.ok(list);
    }
}





