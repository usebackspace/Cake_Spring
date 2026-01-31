package com.example.first_project.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.first_project.model.enums.OrderStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class Orders {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne //beacuse many orders belongs one customer(one customer can place multiple orders)
    @JoinColumn(name="user_id") //user_id column in orders table stores the foreign key referencing User.id.
    private Users user;

    @ManyToOne //because a single cake my appear to many orders
    @JoinColumn(name="cake_id") //cake_id cloumn in orders table store the foreign kry referencing User.id
    private Cakes cake;

    @Lob
    private byte[] customImage;

    @Lob
    private String instructions;

    private Integer weight;

    private Integer quantity;

    private LocalDateTime orderAt;

    private LocalDate deliveryDate;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @ManyToOne //because one order can belongs to many multiple addresses
    @JoinColumn(name="address_id")
    private Address address;

    public Orders(){

        this.quantity=1;
        this.weight=1000;
        this.orderAt = LocalDateTime.now();
        // this.deliveryDate = LocalDate.now().plusDays(2);
        this.instructions = "None";
        this.status = OrderStatus.PENDING; // or whatever default you want

    }
    
}
