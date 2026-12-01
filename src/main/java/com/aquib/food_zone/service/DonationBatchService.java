package com.aquib.food_zone.service;

import com.aquib.food_zone.dto.DonationBatchRequest;
import com.aquib.food_zone.dto.DonationBatchResponse;
import com.aquib.food_zone.entity.DonationBatch;
import com.aquib.food_zone.entity.Donor;
import com.aquib.food_zone.repository.DonationBatchRepository;
import com.aquib.food_zone.repository.DonorRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class DonationBatchService {

    private final DonationBatchRepository donationBatchRepository;
    private final DonorRepository donorRepository;

    public DonationBatchService(
            DonationBatchRepository donationBatchRepository,
            DonorRepository donorRepository) {
        this.donationBatchRepository = donationBatchRepository;
        this.donorRepository = donorRepository;
    }

    public DonationBatchResponse createDonationBatch(DonationBatchRequest request) {

        Donor donor = donorRepository.findById(request.getDonorId())
                .orElseThrow(() -> new RuntimeException("Donor not found"));

        DonationBatch batch = new DonationBatch();

        batch.setFoodType(request.getFoodType());
        batch.setWeightInKg(request.getWeightInKg());
        batch.setExpiryDate(request.getExpiryDate());
        batch.setStatus(request.getStatus());
        batch.setCreatedAt(LocalDateTime.now());

        // Maintain both sides of the relationship
        donor.addDonationBatch(batch);

        DonationBatch savedBatch = donationBatchRepository.save(batch);

        return new DonationBatchResponse(
                savedBatch.getId(),
                savedBatch.getFoodType(),
                savedBatch.getWeightInKg(),
                savedBatch.getExpiryDate(),
                savedBatch.getStatus(),
                savedBatch.getCreatedAt(),
                savedBatch.getDonor().getId()
        );
    }
}