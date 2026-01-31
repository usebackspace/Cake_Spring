package com.example.first_project.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.first_project.model.Cakes;
import com.example.first_project.model.Cart;
import com.example.first_project.model.Users;

public interface CartRepository extends JpaRepository<Cart, Long>{
    List<Cart> findByUser(Users user);
    Optional<Cart> findByUserAndCake(Users user, Cakes cake);
}
