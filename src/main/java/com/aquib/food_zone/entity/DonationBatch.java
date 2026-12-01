package com.aquib.food_zone.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "donation_batches")
public class DonationBatch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    String foodType;
    double weightInKg;
    LocalDate expiryDate;
    String status;
    LocalDateTime createdAt;
    @ManyToOne
    @JoinColumn(name = "donor_id")
    Donor donor;

}
