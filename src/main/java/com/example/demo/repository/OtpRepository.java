// src/main/java/com/example/auth/repository/OtpRepository.java
package com.example.demo.repository;

import com.example.demo.entity.Otp;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface OtpRepository extends JpaRepository<Otp, Long> {
    Optional<Otp> findTopByMobileOrderByCreatedAtDesc(String mobile);
    void deleteByMobile(String mobile);

    // for email OTP
    Optional<Otp> findTopByEmailOrderByCreatedAtDesc(String email);
    void deleteByEmail(String email);
}
