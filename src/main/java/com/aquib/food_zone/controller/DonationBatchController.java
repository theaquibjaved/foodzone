package com.aquib.food_zone.controller;

import com.aquib.food_zone.dto.request.AssignCollectionCenterRequest;
import com.aquib.food_zone.dto.request.DonationBatchRequest;
import com.aquib.food_zone.dto.response.DonationBatchResponse;
import com.aquib.food_zone.security.CustomUserDetails;
import com.aquib.food_zone.service.DonationBatchService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/donation-batches")
public class DonationBatchController {
    private final DonationBatchService donationBatchService;

    public DonationBatchController(DonationBatchService donationBatchService) {
        this.donationBatchService = donationBatchService;
    }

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
