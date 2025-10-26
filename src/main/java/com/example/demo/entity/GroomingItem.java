package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "grooming")
public class GroomingItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String image;

    public GroomingItem() {}

    public GroomingItem(String name, String image) {
        this.name = name;
        this.image = image;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getImage() {
        return image;
    }
    public void setImage(String image) {
        this.image = image;
    }
}
