package com.aquib.food_zone.service;

import com.aquib.food_zone.dto.request.DonationBatchRequest;
import com.aquib.food_zone.dto.response.DonationBatchResponse;
import com.aquib.food_zone.entity.DonationBatch;
import com.aquib.food_zone.entity.Donor;
import com.aquib.food_zone.enums.DonationStatus;
import com.aquib.food_zone.enums.Role;
import com.aquib.food_zone.repository.CollectionCenterRepository;
import com.aquib.food_zone.repository.DonationBatchRepository;
import com.aquib.food_zone.repository.DonorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DonationBatchServiceTest {

    @Mock
    private DonationBatchRepository donationBatchRepository;

    @Mock
    private DonorRepository donorRepository;

    @Mock
    private CollectionCenterRepository collectionCenterRepository;

    @InjectMocks
    private DonationBatchService donationBatchService;

    @Test
    void shouldCreateDonationBatchSuccessfully(){

        DonationBatchRequest request = new DonationBatchRequest();
        request.setFoodType("Vegetables");
        request.setWeightInKg(20);
        request.setExpiryDate(LocalDate.now().plusDays(5));

        Donor donor = new Donor();
        donor.setId(7);

        when(donorRepository.findByUserEmail("ashar@example.com"))
                .thenReturn(Optional.of(donor));

        when(donationBatchRepository.save(any(DonationBatch.class)))
                .thenAnswer(invocation -> {
                    DonationBatch batch = invocation.getArgument(0);
                    batch.setId(19);
                    return batch;
                });

        DonationBatchResponse response =
                donationBatchService.createDonationBatch(
                        request,
                        "ashar@example.com",
                        Role.DONOR
                );

        assertNotNull(response);
        assertEquals(19, response.getId());
        assertEquals("Vegetables", response.getFoodType());
        assertEquals(20.0, response.getWeightInKg());
        assertEquals(DonationStatus.AVAILABLE, response.getStatus());
        assertEquals(7, response.getDonorId());

        verify(donorRepository).findByUserEmail("ashar@example.com");
        verify(donationBatchRepository).save(any(DonationBatch.class));

    }


    @Test
    void shouldThrowExceptionWhenDonorProfileNotFound() {

        DonationBatchRequest request = new DonationBatchRequest();
        request.setFoodType("Vegetables");
        request.setWeightInKg(20);
        request.setExpiryDate(LocalDate.now().plusDays(5));

        when(donorRepository.findByUserEmail("ashar@example.com"))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> donationBatchService.createDonationBatch(
                        request,
                        "ashar@example.com",
                        Role.DONOR
                )
        );

        assertEquals("Donor profile not found", exception.getMessage());

        verify(donationBatchRepository, never())
                .save(any(DonationBatch.class));
    }
}
