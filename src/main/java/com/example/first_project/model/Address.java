package com.example.first_project.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Address {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String building;
    private String area;
    private String city;
    private String state;
    private Integer pincode;
    private String contact;

    @ManyToOne //because many address belongs to one user
    @JoinColumn(name="user_id") //user_id column will be created in address table as a foreign key fot the primary key id of the users table
    private Users user;  //reference to users object of java
}
