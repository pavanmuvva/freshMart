package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "trending")
public class TrendingItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String price;
    private String image;

    public TrendingItem() {}

    public TrendingItem(String name, String price, String image) {
        this.name = name;
        this.price = price;
        this.image = image;
    }

    // Getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPrice() { return price; }
    public void setPrice(String price) { this.price = price; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
}
