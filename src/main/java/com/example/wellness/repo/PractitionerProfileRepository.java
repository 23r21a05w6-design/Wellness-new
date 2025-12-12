package com.example.wellness.repo;

import com.example.wellness.model.PractitionerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PractitionerProfileRepository
        extends JpaRepository<PractitionerProfile, Long> {

    Optional<PractitionerProfile> findByUserEmail(String email);
}
