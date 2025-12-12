package com.example.wellness.controller;

import com.example.wellness.model.Session;
import com.example.wellness.repo.SessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/session")
@RequiredArgsConstructor
public class SessionController {

    private final SessionRepository repo;

    @PostMapping
    public Session create(@RequestBody Session session) {
        return repo.save(session);
    }
}
