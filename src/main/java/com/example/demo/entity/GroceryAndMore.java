package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "grocery_and_more", uniqueConstraints = {@UniqueConstraint(columnNames = {"name"})})
public class GroceryAndMore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private String image = "";

    public GroceryAndMore() {}

    public GroceryAndMore(String name, String image) {
        this.name = name;
        this.image = image;
    }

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
