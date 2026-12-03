package com.aquib.food_zone.controller;

import com.aquib.food_zone.dto.AssignCollectionCenterRequest;
import com.aquib.food_zone.dto.DonationBatchRequest;
import com.aquib.food_zone.dto.DonationBatchResponse;
import com.aquib.food_zone.service.DonationBatchService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/donation-batches")
public class DonationBatchController {
    private final DonationBatchService donationBatchService;

    public DonationBatchController(DonationBatchService donationBatchService) {
        this.donationBatchService = donationBatchService;
    }

    @PostMapping
    public ResponseEntity<DonationBatchResponse> createDonationBatch(
            @Valid @RequestBody DonationBatchRequest request) {

        DonationBatchResponse response = donationBatchService.createDonationBatch(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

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
