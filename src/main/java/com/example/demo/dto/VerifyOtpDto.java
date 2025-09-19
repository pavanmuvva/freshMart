// src/main/java/com/example/auth/dto/VerifyOtpDto.java
package com.example.demo.dto;

public class VerifyOtpDto {
    private String mobile;
    private String email; // added for email OTP
    private String otp;

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getOtp() { return otp; }
    public void setOtp(String otp) { this.otp = otp; }
}
