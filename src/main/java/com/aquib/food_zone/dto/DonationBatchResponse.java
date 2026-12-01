package com.aquib.food_zone.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class DonationBatchResponse {

    private int id;
    private String foodType;
    private double weightInKg;
    private LocalDate expiryDate;
    private String status;
    private LocalDateTime createdAt;
    private int donorId;

    public DonationBatchResponse(
            int id,
            String foodType,
            double weightInKg,
            LocalDate expiryDate,
            String status,
            LocalDateTime createdAt,
            int donorId) {

        this.id = id;
        this.foodType = foodType;
        this.weightInKg = weightInKg;
        this.expiryDate = expiryDate;
        this.status = status;
        this.createdAt = createdAt;
        this.donorId = donorId;
    }

    public int getId() {
        return id;
    }

    public String getFoodType() {
        return foodType;
    }

    public double getWeightInKg() {
        return weightInKg;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public int getDonorId() {
        return donorId;
    }
}