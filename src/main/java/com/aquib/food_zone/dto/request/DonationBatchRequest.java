package com.aquib.food_zone.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Schema(description = "Request payload for registering a food donation")
public class DonationBatchRequest {

    private String foodType;

    private double weightInKg;

    @NotNull(message = "Expiry date is needed")
    private LocalDate expiryDate;

    private Integer donorId;
}