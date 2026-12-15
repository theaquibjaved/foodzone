package com.aquib.food_zone.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class DonationBatchRequest {

    private String foodType;

    private double weightInKg;

    @NotNull(message = "Expiry date is needed")
    private LocalDate expiryDate;

    private Integer donorId;
}