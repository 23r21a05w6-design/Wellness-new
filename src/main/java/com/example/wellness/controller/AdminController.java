package com.example.wellness.controller;

import com.example.wellness.model.PractitionerProfile;
import com.example.wellness.service.PractitionerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final PractitionerService practitionerService;

    @PutMapping("/practitioner/{id}/approve")
    public ResponseEntity<?> approve(@PathVariable Long id) {
        practitionerService.approvePractitioner(id);
        return ResponseEntity.ok("Approved");
    }

    @PutMapping("/practitioner/{id}/reject")
    public ResponseEntity<?> reject(@PathVariable Long id) {
        practitionerService.rejectPractitioner(id);
        return ResponseEntity.ok("Rejected");
    }
}
