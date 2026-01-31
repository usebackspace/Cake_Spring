package com.example.first_project.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.first_project.model.Cakes;
import com.example.first_project.model.enums.Category;


public interface CakeRepository extends JpaRepository<Cakes, Long> {

    List<Cakes> findByCategory(Category category);
    
}
