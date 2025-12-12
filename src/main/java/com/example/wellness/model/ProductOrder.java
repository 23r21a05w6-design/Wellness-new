package com.example.wellness.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class ProductOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String productName;
    private int quantity;
    private double price;
    private String status;
}
