package com.sarankirthic.ecom.repository;

import com.sarankirthic.ecom.model.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerOrderRepository extends JpaRepository<CustomerOrder, Long> {
}
