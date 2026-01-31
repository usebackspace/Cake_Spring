package com.example.first_project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.first_project.model.Orders;
import com.example.first_project.model.Users;
import com.example.first_project.model.enums.OrderStatus;

public interface OrderRepository extends JpaRepository<Orders, Long>{
    
    List<Orders> findAllByOrderByOrderAtDesc();
    // Fetch all orders for a user, sorted by most recent first
    List<Orders> findByUserOrderByOrderAtDesc(Users user);

    // Optional: Fetch all orders for a user filtered by status
    List<Orders> findByUserAndStatus(Users user, OrderStatus status);
}

