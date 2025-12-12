package com.example.wellness.service;

import com.example.wellness.model.PractitionerProfile;
import com.example.wellness.repo.PractitionerProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PractitionerService {

    private final PractitionerProfileRepository practitionerProfileRepository;

    public PractitionerProfile approvePractitioner(Long id) {
        PractitionerProfile p = practitionerProfileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Practitioner not found"));

        p.setVerificationStatus("APPROVED");
        return practitionerProfileRepository.save(p);
    }

    // ✅ ADD THIS METHOD (THIS WAS MISSING)
    public PractitionerProfile rejectPractitioner(Long id) {
        PractitionerProfile p = practitionerProfileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Practitioner not found"));

        p.setVerificationStatus("REJECTED");
        return practitionerProfileRepository.save(p);
    }
}
