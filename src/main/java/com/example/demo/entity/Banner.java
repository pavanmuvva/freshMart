// src/main/java/com/example/demo/entity/Banner.java
package com.example.demo.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "banners")
public class Banner {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "image_url", nullable = false)
    private String image;

    @NotBlank
    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String subtitle;

    @Embedded
    private Cta cta;

    public Banner() {}

    public Banner(Long id, String image, String title, String subtitle, Cta cta) {
        this.id = id;
        this.image = image;
        this.title = title;
        this.subtitle = subtitle;
        this.cta = cta;
    }

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSubtitle() { return subtitle; }
    public void setSubtitle(String subtitle) { this.subtitle = subtitle; }
    public Cta getCta() { return cta; }
    public void setCta(Cta cta) { this.cta = cta; }
}
