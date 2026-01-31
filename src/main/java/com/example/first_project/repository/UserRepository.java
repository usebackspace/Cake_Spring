package com.example.first_project.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.first_project.model.Users;

public interface UserRepository extends JpaRepository <Users, Long>{
    
    Optional<Users> findByUsername(String user);
}
