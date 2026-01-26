
package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import java.util.List;
import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.repository.CustomerReturnRepo;

@RestController
@RequestMapping("/api/returns")
public class CustomerReturnController {

    @Autowired
    private CustomerReturnRepo repo;

    @PostMapping
    public ResponseEntity<CustomerReturn> create(@RequestBody CustomerReturn cr) {
        return new ResponseEntity<>(repo.save(cr), HttpStatus.CREATED);
    }

    @GetMapping
    public List<CustomerReturn> getAll() {
        return repo.findAll();
    }
}

