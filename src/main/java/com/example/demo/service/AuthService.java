// src/main/java/com/example/auth/service/AuthService.java
package com.example.demo.service;

import com.example.demo.entity.Otp;
import com.example.demo.entity.User;
import com.example.demo.repository.OtpRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final OtpRepository otpRepository;
    private final Random random = new Random();

    private static final int OTP_EXPIRY_MINUTES = 5;

    public AuthService(UserRepository userRepository, OtpRepository otpRepository) {
        this.userRepository = userRepository;
        this.otpRepository = otpRepository;
    }

    // ==============================
    // Mobile OTP methods (existing)
    // ==============================
    @Transactional
    public String requestOtp(String mobile) {
        userRepository.findByMobile(mobile).orElseGet(() -> {
            User u = new User();
            u.setMobile(mobile);
            u.setVerified(false);
            return userRepository.save(u);
        });

        String otp = generateNumericOtp(6);
        LocalDateTime expiresAt = LocalDateTime.now().plusMinutes(OTP_EXPIRY_MINUTES);

        otpRepository.deleteByMobile(mobile);

        Otp otpEntity = new Otp();
        otpEntity.setMobile(mobile);
        otpEntity.setCode(otp);
        otpEntity.setExpiresAt(expiresAt);
        otpRepository.save(otpEntity);

        // TODO: integrate SMS provider
        return otp;
    }

    @Transactional
    public boolean verifyOtp(String mobile, String code) {
        Optional<Otp> o = otpRepository.findTopByMobileOrderByCreatedAtDesc(mobile);
        if (o.isEmpty()) return false;

        Otp otp = o.get();
        if (otp.getExpiresAt().isBefore(LocalDateTime.now())) return false;
        if (!otp.getCode().equals(code)) return false;

        Optional<User> userOpt = userRepository.findByMobile(mobile);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            user.setVerified(true);
            user.setUpdatedAt(LocalDateTime.now());
            userRepository.save(user);
        } else {
            User newUser = new User();
            newUser.setMobile(mobile);
            newUser.setVerified(true);
            userRepository.save(newUser);
        }

        otpRepository.deleteByMobile(mobile);
        return true;
    }

    // ==============================
    // Email OTP methods (newly added)
    // ==============================
    @Transactional
    public String requestOtpByEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email is required");
        }

        userRepository.findByEmail(email).orElseGet(() -> {
            User u = new User();
            u.setEmail(email);
            u.setVerified(false);
            return userRepository.save(u);
        });

        String otp = generateNumericOtp(6);
        LocalDateTime expiresAt = LocalDateTime.now().plusMinutes(OTP_EXPIRY_MINUTES);

        otpRepository.deleteByEmail(email);

        Otp otpEntity = new Otp();
        otpEntity.setEmail(email);
        otpEntity.setCode(otp);
        otpEntity.setExpiresAt(expiresAt);
        otpRepository.save(otpEntity);

        // TODO: integrate Email service (SMTP, SendGrid etc.)
        return otp;
    }

    @Transactional
    public boolean verifyOtpByEmail(String email, String code) {
        Optional<Otp> o = otpRepository.findTopByEmailOrderByCreatedAtDesc(email);
        if (o.isEmpty()) return false;

        Otp otp = o.get();
        if (otp.getExpiresAt().isBefore(LocalDateTime.now())) return false;
        if (!otp.getCode().equals(code)) return false;

        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            user.setVerified(true);
            user.setUpdatedAt(LocalDateTime.now());
            userRepository.save(user);
        } else {
            User newUser = new User();
            newUser.setEmail(email);
            newUser.setVerified(true);
            userRepository.save(newUser);
        }

        otpRepository.deleteByEmail(email);
        return true;
    }

    // ==============================
    // Utility
    // ==============================
    private String generateNumericOtp(int length) {
        int min = (int)Math.pow(10, length-1);
        int max = (int)Math.pow(10, length) - 1;
        int number = min + random.nextInt(max - min + 1);
        return String.valueOf(number);
    }
}
