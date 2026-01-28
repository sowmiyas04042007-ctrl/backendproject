package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.repository.CustomerReturnRepo;

@Service
public class CustomerReturnServiceImpl implements CustomerReturnService {

    @Autowired
    private CustomerReturnRepo repo;

    public CustomerReturn addReturn(CustomerReturn cr) {
        return repo.save(cr);
    }

    public List<CustomerReturn> getAllReturns() {
        return repo.findAll();
    }
}

