package com.example.wellness.repo;

import com.example.wellness.model.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SessionRepository extends JpaRepository<Session, Long> {

    List<Session> findByUserId(Long userId);

    List<Session> findByPractitionerId(Long practitionerId);
}
