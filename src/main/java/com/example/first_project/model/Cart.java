package com.example.first_project.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Cart {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne //because user can have many cart item and each cart belongs to only one user
    @JoinColumn(name="user_id") ////Creates a column user_id in the cart table that stores the foreign key to User.id
    private Users user;

    @ManyToOne   //Each cart item references one pet, but a pet can appear in many carts.
    @JoinColumn(name="cake_id")
    private Cakes cake;

    private Integer weight = 1000;
    
    private Integer quantity = 1;
    
    private String instruction;

    private LocalDate deliveryDate;

    public Cart(){
        this.deliveryDate = LocalDate.now().plusDays(2);
    }
    
}
