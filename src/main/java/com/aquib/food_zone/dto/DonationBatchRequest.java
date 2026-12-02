package com.aquib.food_zone.dto;

import com.aquib.food_zone.enums.DonationStatus;

import java.time.LocalDate;

public class DonationBatchRequest {

    private String foodType;
    private double weightInKg;
    private LocalDate expiryDate;
    private int donorId;
    private int collectionCenterId;

    public String getFoodType() {
        return foodType;
    }

    public void setFoodType(String foodType) {
        this.foodType = foodType;
    }

    public double getWeightInKg() {
        return weightInKg;
    }

    public void setWeightInKg(double weightInKg) {
        this.weightInKg = weightInKg;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public int getDonorId() {
        return donorId;
    }

    public void setDonorId(int donorId) {
        this.donorId = donorId;
    }

    public int getCollectionCenterId() {
        return collectionCenterId;
    }
}