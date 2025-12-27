package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

import com.examly.springapp.model.LoanType;
import com.examly.springapp.service.LoanTypeService;

@RestController
@RequestMapping("/api/loantypes")
public class LoanTypeController {

    @Autowired
    private LoanTypeService service;

    // CREATE 
    @PostMapping
    public ResponseEntity<LoanType> add(@RequestBody LoanType type){
        return new ResponseEntity<>(service.add(type), HttpStatus.CREATED);
    }

    // GET ALL 
    @GetMapping
    public List<LoanType> getAll(){
        return service.getAll();
    }

    // UPDATE 
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody LoanType type){
        LoanType updated = service.update(id,type);
        if(updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
        LoanType type = service.getById(id);
        if(type==null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(type);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        if(service.delete(id)) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }
}



