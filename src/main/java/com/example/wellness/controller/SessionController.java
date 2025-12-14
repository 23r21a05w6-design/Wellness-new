package com.example.wellness.controller;

import com.example.wellness.model.Session;
import com.example.wellness.repo.SessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/session")
@RequiredArgsConstructor
public class SessionController {

    private final SessionRepository repo;

    @PostMapping
    public Session create(@RequestBody Session session) {
        session.setStatus("BOOKED");
        return repo.save(session);
    }

    @GetMapping("/practitioner/{id}")
    public List<Session> practitionerSessions(@PathVariable Long id) {
        return repo.findByPractitionerId(id);
    }

    @PutMapping("/{id}/status")
    public Session updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        Session session = repo.findById(id).orElseThrow();
        session.setStatus(body.get("status"));
        return repo.save(session);
    }
}
