package com.aquib.food_zone.entity;

import com.aquib.food_zone.enums.DonationStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "donation_batches")
@Getter
@Setter
public class DonationBatch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String foodType;

    private double weightInKg;

    private LocalDate expiryDate;

    @Enumerated(EnumType.STRING)
    private DonationStatus status;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "donor_id")
    private Donor donor;

    @ManyToOne
    @JoinColumn(name = "collection_center_id")
    private CollectionCenter collectionCenter;
}