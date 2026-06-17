package com.nic.controller;

import com.nic.entity.User;
import com.nic.repository.UserRepository;
import com.nic.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> credentials) {
        Authentication auth = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                credentials.get("userName"), 
                credentials.get("password")));
        String token = jwtUtil.generateToken(auth.getName());
        return Map.of("token", token);
    }
    
    @PostMapping("/logout")
    public Map<String, String> logout() {
        return Map.of("message", "Logged out");
    }
    
    @GetMapping("/me")
    public User me(Authentication auth) {
        return userRepository.findByUserName(auth.getName()).orElseThrow();
    }
}
