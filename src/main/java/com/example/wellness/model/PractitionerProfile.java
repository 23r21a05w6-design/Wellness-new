package com.example.wellness.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "practitioner_profile")
public class PractitionerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String specialization;

    private String verificationStatus;

    private double rating;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}
