package com.aquib.food_zone.dto;

import com.aquib.food_zone.enums.DonationStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class DonationBatchResponse {

    private int id;
    private String foodType;
    private double weightInKg;
    private LocalDate expiryDate;
    private DonationStatus status;
    private LocalDateTime createdAt;
    private int donorId;

    public DonationBatchResponse(
            int id,
            String foodType,
            double weightInKg,
            LocalDate expiryDate,
            DonationStatus status,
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

    public DonationStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public int getDonorId() {
        return donorId;
    }
}