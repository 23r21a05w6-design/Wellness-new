package com.example.wellness.controller;

import com.example.wellness.model.PractitionerProfile;
import com.example.wellness.model.User;
import com.example.wellness.repo.PractitionerProfileRepository;
import com.example.wellness.repo.UserRepository;
import com.example.wellness.security.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/practitioner")
@RequiredArgsConstructor
public class PractitionerController {

    private final PractitionerProfileRepository repo;
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    @PostMapping("/profile")
    public PractitionerProfile create(@RequestBody PractitionerProfile profile, HttpServletRequest request) {

        String token = request.getHeader("Authorization").substring(7);
        String email = jwtUtil.extractEmail(token);
        User user = userRepository.findByEmail(email).orElseThrow();

        profile.setUser(user);
        profile.setVerificationStatus("PENDING");

        return repo.save(profile);
    }

    @GetMapping("/profile")
    public PractitionerProfile myProfile(HttpServletRequest request) {

        String token = request.getHeader("Authorization").substring(7);
        String email = jwtUtil.extractEmail(token);
       System.out.println("email:"+email);
        return repo.findByUserEmail(email).orElseThrow(()-> new RuntimeException("user not found"));
    }
}
