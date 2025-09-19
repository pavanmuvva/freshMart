// src/main/java/com/example/auth/repository/UserRepository.java
package com.example.demo.repository;

import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByMobile(String mobile);
    boolean existsByMobile(String mobile);

    // for email
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);

//    boolean existsByPhone(String phone);
}
