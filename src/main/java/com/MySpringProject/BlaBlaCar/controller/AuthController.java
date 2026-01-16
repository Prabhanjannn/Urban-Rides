package com.MySpringProject.BlaBlaCar.controller;

import com.MySpringProject.BlaBlaCar.entity.User;
import com.MySpringProject.BlaBlaCar.repository.UserRepository;
import com.MySpringProject.BlaBlaCar.security.JwtUtil;
import com.MySpringProject.BlaBlaCar.dto.LoginRequest;
import com.MySpringProject.BlaBlaCar.dto.RegisterRequest;
import com.MySpringProject.BlaBlaCar.dto.AuthResponse;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import com.MySpringProject.BlaBlaCar.dto.ResetPasswordRequest;


@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    // ✅ REGISTER
    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setRole(request.getRole());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);

        String token = jwtUtil.generateToken(
                user.getEmail(),
                "ROLE_" + user.getRole().name()   // ✅ FIXED
        );


        return new AuthResponse(
        	    token,
        	    user.getRole().name(),
        	    user.getId(),
        	    user.getName()
        	);

    }

    // ✅ LOGIN
    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!passwordEncoder.matches(
                request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(
                user.getEmail(),
                "ROLE_" + user.getRole().name()
        );


        return new AuthResponse(
        	    token,
        	    user.getRole().name(),
        	    user.getId(),
        	    user.getName()
        	);
        
        

    }
    
    @PostMapping("/reset-password")
    public String resetPassword(@RequestBody ResetPasswordRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Email not found"));

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);

        return "Password reset successful";
    }

}
