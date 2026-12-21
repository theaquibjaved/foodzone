package com.aquib.food_zone.controller;

import com.aquib.food_zone.dto.request.AssignCollectionCenterRequest;
import com.aquib.food_zone.dto.request.DonationBatchRequest;
import com.aquib.food_zone.dto.response.DonationBatchResponse;
import com.aquib.food_zone.security.CustomUserDetails;
import com.aquib.food_zone.service.DonationBatchService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/donation-batches")
@Tag(name = "Donation Batches", description = "APIs for managing food donations")
public class DonationBatchController {
    private final DonationBatchService donationBatchService;

    public DonationBatchController(DonationBatchService donationBatchService) {
        this.donationBatchService = donationBatchService;
    }

    @Operation(summary = "Create a donation batch",
            description = "Allows a donor/admin to register a new food donation.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Donation batch created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request body or validation failed"),
            @ApiResponse(responseCode = "401", description = "Authentication required or JWT is invalid"),
            @ApiResponse(responseCode = "403", description = "User does not have permission to create a donation batch"),
            @ApiResponse(responseCode = "404", description = "Donor not found")
    })
    @PreAuthorize("hasAnyRole('ADMIN', 'DONOR')")
    @PostMapping
    public ResponseEntity<DonationBatchResponse> createDonationBatch(
            @Valid @RequestBody DonationBatchRequest request,
            @AuthenticationPrincipal CustomUserDetails userDetails) {

        DonationBatchResponse response = donationBatchService.createDonationBatch(
                request,
                userDetails.getUsername(),
                userDetails.getUser().getRole());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{batchId}/assign")
    @Operation(summary = "Assign a collection center",
            description = "Assigns a collection center to a donation batch for food collection.")
    public ResponseEntity<DonationBatchResponse> assignCollectionCenter(
            @PathVariable int batchId,
            @RequestBody AssignCollectionCenterRequest request){

        DonationBatchResponse response =
                donationBatchService.assignCollectionCenter(
                        batchId,
                        request.getCollectionCenterId()
                );

        return ResponseEntity.ok(response);
    }
}
