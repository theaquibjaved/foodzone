package com.aquib.food_zone.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

import java.util.*;

@Entity
@Table(name = "collection_centers")
@Getter
@Setter
public class CollectionCenter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank
    private String name;

    @NotBlank
    private String city;

    @NotBlank
    private String address;

    @Positive
    private double capacityInKg;

    @PositiveOrZero
    private double occupiedCapacityInKg;

    @OneToMany(mappedBy = "collectionCenter")
    private List<DonationBatch> donationBatches = new ArrayList<>();

    public void addDonationBatch(DonationBatch batch){
        donationBatches.add(batch);
        batch.setCollectionCenter(this);
    }

    public double getAvailableCapacityInKg() {
        return this.capacityInKg - this.occupiedCapacityInKg;
    }
}
