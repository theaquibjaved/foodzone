package com.aquib.food_zone.service;

import com.aquib.food_zone.dto.request.DonationBatchRequest;
import com.aquib.food_zone.dto.response.DonationBatchResponse;
import com.aquib.food_zone.entity.CollectionCenter;
import com.aquib.food_zone.entity.DonationBatch;
import com.aquib.food_zone.entity.Donor;
import com.aquib.food_zone.enums.DonationStatus;
import com.aquib.food_zone.enums.Role;
import com.aquib.food_zone.exception.BadRequestException;
import com.aquib.food_zone.exception.ConflictException;
import com.aquib.food_zone.exception.ResourceNotFoundException;
import com.aquib.food_zone.repository.CollectionCenterRepository;
import com.aquib.food_zone.repository.DonationBatchRepository;
import com.aquib.food_zone.repository.DonorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class DonationBatchService {

    private final DonationBatchRepository donationBatchRepository;
    private final DonorRepository donorRepository;
    private final CollectionCenterRepository collectionCenterRepository;

    private static void validateExpiryDate(LocalDate expiryDate){
        if(expiryDate == null){
            throw new IllegalArgumentException("Null expiry date");
        }
        if(expiryDate.isBefore(LocalDate.now())){
            throw new IllegalArgumentException("Expiry date can not be in past");
        }
    }

    public DonationBatchResponse createDonationBatch(DonationBatchRequest request, String userEmail, Role role) {
        log.info("Creating donation batch");

        Donor donor;

        if (role == Role.DONOR) {
            donor = donorRepository.findByUserEmail(userEmail)
                    .orElseThrow(() -> new RuntimeException("Donor profile not found"));

        } else if (role == Role.ADMIN) {
            log.info("ADMIN requested donor ID: {}", request.getDonorId());
            if (request.getDonorId() == null) {
                throw new RuntimeException("Donor ID is required for ADMIN");
            }

            donor = donorRepository.findById(request.getDonorId())
                    .orElseThrow(() ->
                            new RuntimeException("Donor not found"));

        } else {
            throw new RuntimeException("Unauthorized role");
        }

        DonationBatch batch = new DonationBatch();
        LocalDate expiryDate = request.getExpiryDate();
        validateExpiryDate(expiryDate);
;
        batch.setFoodType(request.getFoodType());
        batch.setWeightInKg(request.getWeightInKg());
        batch.setExpiryDate(expiryDate);
        batch.setStatus(DonationStatus.AVAILABLE);
        batch.setCreatedAt(LocalDateTime.now());

        donor.addDonationBatch(batch);

        DonationBatch savedBatch = donationBatchRepository.save(batch);
        log.info("Donation batch created successfully with ID: {}", savedBatch.getId());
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


    @Transactional
    public DonationBatchResponse assignCollectionCenter(
            int batchId, int collectionCenterId) {

        log.info("Assigning batch {} to collection center {}",
                batchId, collectionCenterId);

        // Check if donation batch exists
        DonationBatch batch = donationBatchRepository.findById(batchId)
                .orElseThrow(() -> {
                    log.warn("Batch {} not found", batchId);
                    return new ResourceNotFoundException("Donation batch not found");
                });

        // Check if collection center exists
        CollectionCenter collectionCenter = collectionCenterRepository
                .findById(collectionCenterId)
                .orElseThrow(() -> {
                    log.warn("Collection center {} not found", collectionCenterId);
                    return new ResourceNotFoundException("Collection center not found");
                });

        // Check availability
        if (batch.getStatus() != DonationStatus.AVAILABLE) {
            log.warn("Batch {} is not available", batchId);
            throw new ConflictException(
                    "Only available donation batches will be assigned");
        }

        // Check whether batch is already assigned
        if (batch.getCollectionCenter() != null) {
            log.warn("Batch {} is already assigned", batchId);
            throw new ConflictException(
                    "Donation batch is already assigned");
        }

        // Check expiry
        if (batch.getExpiryDate() == null ||
                batch.getExpiryDate().isBefore(LocalDate.now())) {

            log.warn("Batch {} is expired or has no expiry date", batchId);
            throw new BadRequestException(
                    "Cannot assign an expired donation batch");
        }

        // Check capacity
        if (collectionCenter.getAvailableCapacityInKg()
                < batch.getWeightInKg()) {

            log.warn("Insufficient capacity at collection center {}",
                    collectionCenterId);

            throw new ConflictException(
                    "Insufficient collection center capacity");
        }

        collectionCenter.setOccupiedCapacityInKg(
                collectionCenter.getOccupiedCapacityInKg()
                        + batch.getWeightInKg());

        collectionCenter.addDonationBatch(batch);

        batch.setStatus(DonationStatus.ASSIGNED);

        collectionCenterRepository.save(collectionCenter);

        DonationBatch savedBatch = donationBatchRepository.save(batch);

        log.info("Batch {} successfully assigned to collection center {}",
                savedBatch.getId(), collectionCenterId);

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