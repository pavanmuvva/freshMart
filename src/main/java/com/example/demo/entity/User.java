// src/main/java/com/example/auth/model/User.java
package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users", indexes = {
        @Index(columnList = "mobile", name = "idx_user_mobile"),
        @Index(columnList = "email", name = "idx_user_email")
})
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // existing contact fields
    @Column(unique = true, length = 15, nullable = true)
    private String mobile;

    @Column(unique = true, length = 100, nullable = true)
    private String email;

    @Column(nullable = false)
    private boolean verified = false;

    private String firstName;
    private String lastName;

    // new fields from JSON payload
    private String name;

//    @Column(length = 15, nullable = true)
//    private String phone;

    private String pincode;
    private String locality;

    @Column(length = 1000)
    private String address;

    private String city;
    private String state;
    private String landmark;

    @Column(length = 15)
    private String alternatePhone;

    // timestamps
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();

    public User() {}

    // --- id ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    // --- mobile / email / verified ---
    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public boolean isVerified() { return verified; }
    public void setVerified(boolean verified) { this.verified = verified; }

    // --- first/last name ---
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    // --- new JSON fields ---
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

//    public String getPhone() { return phone; }
//    public void setPhone(String phone) { this.phone = phone; }

    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }

    public String getLocality() { return locality; }
    public void setLocality(String locality) { this.locality = locality; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getLandmark() { return landmark; }
    public void setLandmark(String landmark) { this.landmark = landmark; }

    public String getAlternatePhone() { return alternatePhone; }
    public void setAlternatePhone(String alternatePhone) { this.alternatePhone = alternatePhone; }

    // --- timestamps ---
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
