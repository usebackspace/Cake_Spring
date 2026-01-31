package com.example.first_project.model;

import com.example.first_project.model.enums.Category;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Cakes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private Category category;

    private String smallDescription;

    @Lob
    private String description;

    private Integer sellingPrice;
    private Integer discountedPrice;

    @Lob
    @Column(name = "cake_image", columnDefinition = "LONGBLOB")
    private byte[] cakeImage;

    
}
