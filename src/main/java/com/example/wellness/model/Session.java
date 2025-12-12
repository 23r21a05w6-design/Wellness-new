package com.example.wellness.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long practitionerId;
    private String date;
    private String status;
}
