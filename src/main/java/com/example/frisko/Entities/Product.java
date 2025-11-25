package com.example.frisko.Entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    @Column(name = "name_prod")
    private String nameProd;
    @Column(name = "price_prod")
    private Double priceProd;
    @Column(name = "quantity_prod")
    private Double quantityProd;
    @Column(name = "image")
    private String image;

    public Product() {
    }

}
