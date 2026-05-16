package com.prudhvi.spring_ecommerce.Repository;

import com.prudhvi.spring_ecommerce.Entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
