// src/main/java/com/example/auth/controller/AuthController.java
package com.example.demo.controller;

import com.example.demo.dto.OtpRequestDto;
import com.example.demo.dto.UserDto;
import com.example.demo.dto.VerifyOtpDto;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.AuthService;
import com.example.demo.service.TwilioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@CrossOrigin
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    private final UserRepository userRepo;
    private final TwilioService twilioService;

    // ✅ Single constructor with all dependencies
    public AuthController(AuthService authService, UserRepository userRepo, TwilioService twilioService) {
        this.authService = authService;
        this.userRepo = userRepo;
        this.twilioService = twilioService;
    }

    // request OTP - POST /api/auth/request-otp
    @PostMapping("/request-otp")
    public ResponseEntity<?> requestOtp(@RequestBody OtpRequestDto dto) {
        if (dto.getMobile() == null || dto.getMobile().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("mobile is required");
        }
        System.out.println("mobile: " + dto.getMobile());
        // Generate OTP
        String otp = authService.requestOtp(dto.getMobile().trim());

        // Send via Twilio
        twilioService.sendOtp(dto.getMobile().trim(), otp);

        return ResponseEntity.ok().body("OTP sent successfully to " + dto.getMobile());
    }

    // verify OTP - POST /api/auth/verify-otp
    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@RequestBody VerifyOtpDto dto) {
        if (dto.getMobile() == null || dto.getOtp() == null) {
            return ResponseEntity.badRequest().body("mobile and otp required");
        }
        boolean ok = authService.verifyOtp(dto.getMobile().trim(), dto.getOtp().trim());
        if (!ok) {
            return ResponseEntity.status(401).body("invalid or expired OTP");
        }
        return ResponseEntity.ok("otp verified");
    }

    // request OTP by email - POST /api/auth/request-otp-email
    @PostMapping("/request-otp-email")
    public ResponseEntity<?> requestOtpByEmail(@RequestBody OtpRequestDto dto) {
        if (dto.getEmail() == null || dto.getEmail().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("email is required");
        }
        String otp = authService.requestOtpByEmail(dto.getEmail().trim());
        return ResponseEntity.ok().body("OTP sent to email (demo): " + otp);
    }

    // verify OTP by email - POST /api/auth/verify-otp-email
    @PostMapping("/verify-otp-email")
    public ResponseEntity<?> verifyOtpByEmail(@RequestBody VerifyOtpDto dto) {
        if (dto.getEmail() == null || dto.getOtp() == null) {
            return ResponseEntity.badRequest().body("email and otp required");
        }
        boolean ok = authService.verifyOtpByEmail(dto.getEmail().trim(), dto.getOtp().trim());
        if (!ok) {
            return ResponseEntity.status(401).body("invalid or expired OTP");
        }
        return ResponseEntity.ok("email otp verified");
    }

    // --- User CRUD for admin/client usage ---
    @PostMapping("/users")
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto dto) {
        // require at least phone or email/mobile (support both old and new payloads)
        boolean noContactProvided = (dto.getAlternatePhone() == null || dto.getAlternatePhone().isEmpty())
                && (dto.getMobile() == null || dto.getMobile().isEmpty())
                && (dto.getEmail() == null || dto.getEmail().isEmpty());
        if (noContactProvided) {
            return ResponseEntity.badRequest().build();
        }

        // Unique checks: prefer phone, then mobile, then email
//        if (dto.getPhone() != null && !dto.getPhone().isEmpty() && userRepo.existsByMobile(dto.getPhone())) {
//            return ResponseEntity.status(409).build();
//        }

        if (dto.getMobile() != null && !dto.getMobile().isEmpty() && userRepo.existsByMobile(dto.getMobile())) {
            return ResponseEntity.status(409).build();
        }

        if (dto.getEmail() != null && !dto.getEmail().isEmpty() && userRepo.existsByEmail(dto.getEmail())) {
            return ResponseEntity.status(409).build();
        }

        User u = new User();

        // map contact/name fields (supporting both old and new DTO shapes)
        u.setName(dto.getName());
//        u.setPhone(dto.getPhone());
        u.setMobile(dto.getMobile());
        u.setAlternatePhone(dto.getAlternatePhone());
        u.setEmail(dto.getEmail());

        // map address-related fields
        u.setPincode(dto.getPincode());
        u.setLocality(dto.getLocality());
        u.setAddress(dto.getAddress());
        u.setCity(dto.getCity());
        u.setState(dto.getState());
        u.setLandmark(dto.getLandmark());

        // preserve old first/last name / verified if present
        u.setFirstName(dto.getFirstName());
        u.setLastName(dto.getLastName());
        u.setVerified(dto.isVerified());

        userRepo.save(u);
        dto.setId(u.getId());
        return ResponseEntity.created(URI.create("/api/auth/users/" + u.getId())).body(dto);
    }

    @GetMapping("/users")
    public List<UserDto> listUsers() {
        return userRepo.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable Long id) {
        return userRepo.findById(id).map(u -> ResponseEntity.ok(toDto(u)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody UserDto dto) {
        return userRepo.findById(id).map(u -> {
            // update name and contact fields
            if (dto.getName() != null) u.setName(dto.getName());

//            if (dto.getPhone() != null && !dto.getPhone().isEmpty()) {
//                // avoid conflict: check if phone is used by another user
//                if (!dto.getPhone().equals(u.getPhone()) && userRepo.existsByMobile(dto.getPhone())) {
//                    return ResponseEntity.<UserDto>status(HttpStatus.CONFLICT).build();
//                }
//                u.setPhone(dto.getPhone());
//            }

            // allow updating mobile/email only if provided (and uniqueness checks)
            if (dto.getMobile() != null && !dto.getMobile().isEmpty()) {
                if (!dto.getMobile().equals(u.getMobile()) && userRepo.existsByMobile(dto.getMobile())) {
                    return ResponseEntity.<UserDto>status(HttpStatus.CONFLICT).build();
                }
                u.setMobile(dto.getMobile());
            }

            if (dto.getEmail() != null && !dto.getEmail().isEmpty()) {
                if (!dto.getEmail().equals(u.getEmail()) && userRepo.existsByEmail(dto.getEmail())) {
                    return ResponseEntity.<UserDto>status(HttpStatus.CONFLICT).build();
                }
                u.setEmail(dto.getEmail());
            }

            // address fields
            if (dto.getPincode() != null) u.setPincode(dto.getPincode());
            if (dto.getLocality() != null) u.setLocality(dto.getLocality());
            if (dto.getAddress() != null) u.setAddress(dto.getAddress());
            if (dto.getCity() != null) u.setCity(dto.getCity());
            if (dto.getState() != null) u.setState(dto.getState());
            if (dto.getLandmark() != null) u.setLandmark(dto.getLandmark());
            if (dto.getAlternatePhone() != null) u.setAlternatePhone(dto.getAlternatePhone());

            // keep backward-compatible first/last name & verified mapping
            u.setFirstName(dto.getFirstName());
            u.setLastName(dto.getLastName());
            u.setVerified(dto.isVerified());

            userRepo.save(u);
            return ResponseEntity.ok(toDto(u));
        }).orElseGet(() -> ResponseEntity.<UserDto>notFound().build());
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        if (!userRepo.existsById(id)) return ResponseEntity.notFound().build();
        userRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private UserDto toDto(User u) {
        UserDto dto = new UserDto();
        dto.setId(u.getId());

        // contact fields (both old and new)
        dto.setName(u.getName());
//        dto.setPhone(u.getPhone());
        dto.setMobile(u.getMobile());
        dto.setAlternatePhone(u.getAlternatePhone());
        dto.setEmail(u.getEmail());

        // address fields
        dto.setPincode(u.getPincode());
        dto.setLocality(u.getLocality());
        dto.setAddress(u.getAddress());
        dto.setCity(u.getCity());
        dto.setState(u.getState());
        dto.setLandmark(u.getLandmark());

        // backward-compatible fields
        dto.setFirstName(u.getFirstName());
        dto.setLastName(u.getLastName());
        dto.setVerified(u.isVerified());
        return dto;
    }
}
