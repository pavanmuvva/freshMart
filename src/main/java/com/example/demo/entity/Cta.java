// src/main/java/com/example/demo/entity/Cta.java
package com.example.demo.entity;


import jakarta.persistence.Embeddable;

@Embeddable
public class Cta {
    private String type;
    private String label;
    private String href;

    public Cta() {}
    public Cta(String type, String label, String href) {
        this.type = type;
        this.label = label;
        this.href = href;
    }

    // getters & setters
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }
    public String getHref() { return href; }
    public void setHref(String href) { this.href = href; }
}
