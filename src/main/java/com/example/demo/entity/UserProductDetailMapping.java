package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class UserProductDetailMapping {
    @Id
    private Long id;
    private String user_id;
    private String product_id;
    private String quantity;
}
