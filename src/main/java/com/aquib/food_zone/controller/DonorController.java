package com.aquib.food_zone.controller;

import com.aquib.food_zone.dto.request.DonorPatchRequest;
import com.aquib.food_zone.dto.request.DonorRequest;
import com.aquib.food_zone.dto.response.DonorResponse;
import com.aquib.food_zone.entity.Donor;
import com.aquib.food_zone.service.DonorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@Tag(name = "Donors", description = "APIs for managing donor information and profiles")
public class DonorController {
    private final DonorService donorService;

    @Operation(summary = "Get all donors",
            description = "Retrieves donors with optional filtering and pagination.")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/api/donors")
    public Page<DonorResponse> getAllDonors(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String name,
            @ParameterObject Pageable pageable){

        Page<Donor> donors = null;

        if (city != null && !city.isBlank() && name != null && !name.isBlank()) {
            donors =  donorService.getDonorsByNameAndCity(name, city, pageable);
        } else if(city != null && !city.isBlank()){
            donors =  donorService.getDonorsByCity(city, pageable);
        } else if(name != null && !name.isBlank()){
            donors =  donorService.getDonorsByName(name, pageable);
        } else {
            donors = donorService.getAllDonors(pageable);
        }

        return donors.map(donor -> {
            DonorResponse response = new DonorResponse();
            response.id = donor.getId();
            response.name = donor.name;
            response.city = donor.city;
            return response;
                }
        );
    }

    @Operation(summary = "Get donor by ID",
            description = "Retrieves donor details using the donor ID.")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/api/donors/{id}")
    public DonorResponse getDonor(@PathVariable int id){
        Donor donor = donorService.getDonorById(id);
        DonorResponse donorResponse = new DonorResponse();
        donorResponse.id = donor.getId();
        donorResponse.name = donor.name;
        donorResponse.city = donor.city;
        return donorResponse;
    }

    @Operation(summary = "Create a donor",
            description = "Registers a new donor.")
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/api/donors")
    public ResponseEntity<DonorResponse> postDonor(@Valid @RequestBody DonorRequest donorRequest){
        Donor donor = new Donor();
        donor.name = donorRequest.name;
        donor.city = donorRequest.city;

        Donor createdDonor = donorService.createDonor(donor);
        DonorResponse donorResponse = new DonorResponse();

        donorResponse.id = createdDonor.getId();
        donorResponse.name = createdDonor.name;
        donorResponse.city = createdDonor.city;

        return ResponseEntity
                .status(201)
                .body(donorResponse);
    }

    @Operation(summary = "Update donor details",
            description = "Updates the details of an existing donor.")
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/api/donors/{id}")
    public ResponseEntity<DonorResponse> updateDonor(
            @PathVariable int id,
            @Valid @RequestBody DonorRequest donorRequest) {

        Donor donor = new Donor();
        donor.name = donorRequest.name;
        donor.city = donorRequest.city;

        Donor updatedDonor = donorService.updateDonor(id, donor);

        DonorResponse response = new DonorResponse();
        response.id = updatedDonor.getId();
        response.name = updatedDonor.name;
        response.city = updatedDonor.city;

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Partially update donor",
            description = "Updates selected fields of an existing donor.")
    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/api/donors/{id}")
    public ResponseEntity<DonorResponse> patchDonor(
            @PathVariable int id,
            @Valid @RequestBody DonorPatchRequest donorPatchRequest) {

        Donor updatedDonor = donorService.patchDonor(id, donorPatchRequest);

        DonorResponse response = new DonorResponse();
        response.id = updatedDonor.getId();
        response.name = updatedDonor.name;
        response.city = updatedDonor.city;

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete a donor",
            description = "Deletes an existing donor using the donor ID.")
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/api/donors/{id}")
    public ResponseEntity<Void> deleteDonor(@PathVariable int id) {
        donorService.deleteDonor(id);
        return ResponseEntity.noContent().build();
    }
}
