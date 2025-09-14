package com.sarankirthic.ecom.repository;

import com.sarankirthic.ecom.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
