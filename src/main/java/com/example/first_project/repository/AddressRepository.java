package com.example.first_project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.first_project.model.Address;
import com.example.first_project.model.Users;

public interface AddressRepository extends JpaRepository<Address, Long>{
    List<Address> findAllByUser(Users user);
}
