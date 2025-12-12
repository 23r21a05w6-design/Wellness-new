package com.example.wellness.controller;

import com.example.wellness.repo.PractitionerProfileRepository;
import com.example.wellness.repo.UserRepository;
import com.example.wellness.security.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;
    private final PractitionerProfileRepository practitionerProfileRepository;
    private final JwtUtil jwtUtil;

    @GetMapping("/dashboard")
    public Object dashboard(HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        jwtUtil.extractEmail(token);

        Map<String, Object> data = new HashMap<>();
        data.put("users", userRepository.findAll());
        data.put("practitioners", practitionerProfileRepository.findAll());
        return data;
    }

    @GetMapping("/profile")
    public Object myProfile(HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        String email = jwtUtil.extractEmail(token);
        return userRepository.findByEmail(email).orElseThrow();
    }
}
