package com.aquib.food_zone.service;

import com.aquib.food_zone.dto.DonationBatchRequest;
import com.aquib.food_zone.dto.DonationBatchResponse;
import com.aquib.food_zone.entity.CollectionCenter;
import com.aquib.food_zone.entity.DonationBatch;
import com.aquib.food_zone.entity.Donor;
import com.aquib.food_zone.enums.DonationStatus;
import com.aquib.food_zone.exception.BadRequestException;
import com.aquib.food_zone.exception.ConflictException;
import com.aquib.food_zone.exception.ResourceNotFoundException;
import com.aquib.food_zone.repository.CollectionCenterRepository;
import com.aquib.food_zone.repository.DonationBatchRepository;
import com.aquib.food_zone.repository.DonorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class DonationBatchService {

    private final DonationBatchRepository donationBatchRepository;
    private final DonorRepository donorRepository;
    private final CollectionCenterRepository collectionCenterRepository;

    public DonationBatchService(
            DonationBatchRepository donationBatchRepository,
            DonorRepository donorRepository, CollectionCenterRepository collectionCenterRepository) {
        this.donationBatchRepository = donationBatchRepository;
        this.donorRepository = donorRepository;
        this.collectionCenterRepository = collectionCenterRepository;
    }

    private static void validateExpiryDate(LocalDate expiryDate){
        if(expiryDate == null){
            throw new IllegalArgumentException("Null expiry date");
        }
        if(expiryDate.isBefore(LocalDate.now())){
            throw new IllegalArgumentException("Expiry date can not be in past");
        }
    }

    public DonationBatchResponse createDonationBatch(DonationBatchRequest request) {

        Donor donor = donorRepository.findById(request.getDonorId())
                .orElseThrow(() -> new RuntimeException("Donor not found"));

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

        // Check if donation batch exists
        DonationBatch batch = donationBatchRepository.findById(batchId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Donation batch not found"));

        // Check if collection center exists
        CollectionCenter collectionCenter = collectionCenterRepository
                .findById(collectionCenterId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Collection center not found"));

        // Check availability
        if (batch.getStatus() != DonationStatus.AVAILABLE){
            throw new ConflictException(
                    "Only available donation batches will be assgined");
        }

        // Check whether batch is already assigned
        if (batch.getCollectionCenter() != null) {
            throw new ConflictException(
                    "Donation batch is already assigned");
        }

        // Check expiry
        if (batch.getExpiryDate() == null ||
                batch.getExpiryDate().isBefore(LocalDate.now())) {
            throw new BadRequestException(
                    "Cannot assign an expired donation batch");
        }

        // Check capacity
        if (collectionCenter.getAvailableCapacityInKg()
                < batch.getWeightInKg()) {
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