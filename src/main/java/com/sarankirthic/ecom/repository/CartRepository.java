package com.sarankirthic.ecom.repository;

import com.sarankirthic.ecom.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {
}
