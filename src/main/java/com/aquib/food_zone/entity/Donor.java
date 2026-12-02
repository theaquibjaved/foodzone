package com.aquib.food_zone.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "donors")
public class Donor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    public String name;
    public String city;
    @OneToMany(mappedBy = "donor")
    List<DonationBatch> donationBatches = new ArrayList<>();


    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return this.id;
    }

    public void addDonationBatch(DonationBatch batch){
        donationBatches.add(batch);
        batch.setDonor(this);
    }
}
