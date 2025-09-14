package com.sarankirthic.ecom.service;

import com.sarankirthic.ecom.model.CustomerOrder;
import com.sarankirthic.ecom.repository.CustomerOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerOrderService {

    @Autowired
    private CustomerOrderRepository customerOrderRepository;

    public CustomerOrder saveOrder(CustomerOrder order) {
        return customerOrderRepository.save(order);
    }

    public CustomerOrder findOrderById(Long id) {
        return customerOrderRepository.findById(id).orElse(null);
    }

}
