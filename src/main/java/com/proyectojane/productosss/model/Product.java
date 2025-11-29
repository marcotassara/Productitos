package com.proyectojane.productosss.model;

import jakarta.persistence.*;
import lombok.Data; // Si no usas Lombok, genera Getters/Setters a mano mi rey

@Data
@Entity
@Table(name = "productos")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    
    // "TEXT" para que quepan URLs largas de imágenes
    @Column(columnDefinition = "TEXT") 
    private String image;

    private Integer price;
    private Integer stock;
}