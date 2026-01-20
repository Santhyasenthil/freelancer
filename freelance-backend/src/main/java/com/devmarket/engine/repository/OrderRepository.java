package com.devmarket.engine.repository;
import com.devmarket.engine.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderRepository extends JpaRepository<Order, Long> { }