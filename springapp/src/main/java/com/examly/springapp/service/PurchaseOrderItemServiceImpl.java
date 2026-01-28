package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.repository.PurchaseOrderItemRepo;

@Service
public class PurchaseOrderItemServiceImpl implements PurchaseOrderItemService {

    @Autowired
    private PurchaseOrderItemRepo repo;

    public PurchaseOrderItem addItem(PurchaseOrderItem item) {
        return repo.save(item);
    }

    public List<PurchaseOrderItem> getAllItems() {
        return repo.findAll();
    }
}

