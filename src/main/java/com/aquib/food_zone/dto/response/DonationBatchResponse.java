package com.aquib.food_zone.dto.response;

import com.aquib.food_zone.enums.DonationStatus;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@Builder
@JsonPropertyOrder({"id", "foodType", "weightInKg", "expiryDate", "status", "createdAt", "donorId"})
public class DonationBatchResponse {

    private int id;
    private String foodType;
    private double weightInKg;
    private LocalDate expiryDate;
    private DonationStatus status;
    private LocalDateTime createdAt;
    private int donorId;
}