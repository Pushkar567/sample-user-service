package com.myservice.app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // Marks this class as a JPA entity (table)
public class Product {

    @Id // Specifies the primary key
    @GeneratedValue(strategy = GenerationType.AUTO) // Auto-generates the ID
    private Long id;

    private String name;
    private double price;

    // Constructors (required by JPA, though default is often enough)
    public Product() {}

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Getters and Setters (Omitted for brevity, but required for access)
    // ...
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
