package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.repository.PurchaseOrderRepo;

@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    @Autowired
    private PurchaseOrderRepo repo;

    public PurchaseOrder addPurchaseOrder(PurchaseOrder po) {
        return repo.save(po);
    }

    public List<PurchaseOrder> getAllPurchaseOrders() {
        return repo.findAll();
    }
}

