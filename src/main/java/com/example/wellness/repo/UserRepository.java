package com.example.wellness.repo;

import com.example.wellness.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
  Optional< User> findByEmail(String email);
}
