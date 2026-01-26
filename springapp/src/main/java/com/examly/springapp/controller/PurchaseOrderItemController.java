
package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import java.util.List;
import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.repository.PurchaseOrderItemRepo;

@RestController
@RequestMapping("/api/purchaseorderitems")
public class PurchaseOrderItemController {

    @Autowired
    private PurchaseOrderItemRepo repo;

    @PostMapping
    public ResponseEntity<PurchaseOrderItem> create(@RequestBody PurchaseOrderItem item) {
        return new ResponseEntity<>(repo.save(item), HttpStatus.CREATED);
    }

    @GetMapping
    public List<PurchaseOrderItem> getAll() {
        return repo.findAll();
    }
}

