package com.aquib.food_zone.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "collection_centers")
public class CollectionCenter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String city;
    private String address;
    private double capacityInKg;
    private double occupiedCapacityInKg;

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
