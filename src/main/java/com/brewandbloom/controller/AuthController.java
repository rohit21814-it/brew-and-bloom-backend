package com.brewandbloom.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "ok", "service", "brew-and-bloom-backend"));
    }

    @PostMapping("/send-otp")
    public ResponseEntity<Map<String, Object>> sendOtp(@RequestBody Map<String, String> payload) {
        String email = payload.getOrDefault("email", "").trim();
        if (email.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("ok", false, "message", "Email is required"));
        }
        // Wire 6-digit OTP generation, TiDB persistence, and JavaMailSender here
        return ResponseEntity.ok(Map.of("ok", true, "email", email, "message", "OTP dispatched"));
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<Map<String, Object>> verifyOtp(@RequestBody Map<String, String> payload) {
        String email = payload.getOrDefault("email", "").trim();
        String otp = payload.getOrDefault("otp", "").trim();
        if (email.isEmpty() || otp.length() != 6) {
            return ResponseEntity.badRequest().body(Map.of("ok", false, "message", "Invalid email or OTP"));
        }
        // Verify otp_code + otp_expires_at in TiDB users table and issue session/role
        return ResponseEntity.ok(Map.of("ok", true, "email", email, "role", "CUSTOMER"));
    }
}
