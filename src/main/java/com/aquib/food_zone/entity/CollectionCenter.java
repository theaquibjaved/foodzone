package com.aquib.food_zone.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.*;

@Entity
@Table(name = "collection_centers")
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
    List<DonationBatch> donationBatches = new ArrayList<>();

    public void addDonationBatch(DonationBatch batch){
        donationBatches.add(batch);
        batch.setCollectionCenter(this);
    }

    public int getId() {
        return id;
    }

    public CollectionCenter setId(int id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public CollectionCenter setName(String name) {
        this.name = name;
        return this;
    }

    public String getCity() {
        return city;
    }

    public CollectionCenter setCity(String city) {
        this.city = city;
        return this;
    }

    public String getAddress() {
        return address;
    }

    public CollectionCenter setAddress(String address) {
        this.address = address;
        return this;
    }

    public double getCapacityInKg() {
        return capacityInKg;
    }

    public CollectionCenter setCapacityInKg(double capacityInKg) {
        this.capacityInKg = capacityInKg;
        return this;
    }


    public double getAvailableCapacityInKg() {
        return this.capacityInKg - this.occupiedCapacityInKg;
    }

    public double getOccupiedCapacityInKg() {
        return occupiedCapacityInKg;
    }

    public CollectionCenter setOccupiedCapacityInKg(double occupiedCapacityInKg) {
        this.occupiedCapacityInKg = occupiedCapacityInKg;
        return this;
    }
}
