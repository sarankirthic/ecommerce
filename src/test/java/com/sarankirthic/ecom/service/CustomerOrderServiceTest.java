package com.sarankirthic.ecom.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.sarankirthic.ecom.model.CustomerOrder;
import com.sarankirthic.ecom.repository.CustomerOrderRepository;
import com.sarankirthic.ecom.service.CustomerOrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

public class CustomerOrderServiceTest {

    @Mock private CustomerOrderRepository customerOrderRepository;
    @InjectMocks private CustomerOrderService customerOrderService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSaveOrder() {
        CustomerOrder order = new CustomerOrder();
        when(customerOrderRepository.save(order)).thenReturn(order);
        CustomerOrder saved = customerOrderService.saveOrder(order);
        assertEquals(order, saved);
    }

    @Test
    void testFindOrderById() {
        CustomerOrder order = new CustomerOrder();
        when(customerOrderRepository.findById(1L)).thenReturn(java.util.Optional.of(order));
        CustomerOrder found = customerOrderService.findOrderById(1L);
        assertNotNull(found);
    }
}
