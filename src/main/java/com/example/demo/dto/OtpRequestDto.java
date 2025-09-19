// src/main/java/com/example/auth/dto/OtpRequestDto.java
package com.example.demo.dto;

public class OtpRequestDto {
    private String mobile;
    private String email; // added for email OTP

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
