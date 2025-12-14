package com.example.wellness.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private Long practitionerId;

    private LocalDateTime dateTime;

    private String status;

    private String notes;
}
