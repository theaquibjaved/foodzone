
package com.aquib.food_zone.controller;

import com.aquib.food_zone.entity.CollectionCenter;
import com.aquib.food_zone.service.CollectionCenterService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/collection-centers")
@Tag(name = "Collection Centers", description = "APIs for managing food collection centers")
public class CollectionCenterController {

    private final CollectionCenterService collectionCenterService;

    public CollectionCenterController(CollectionCenterService collectionCenterService) {
        this.collectionCenterService = collectionCenterService;
    }

    // Create Collection Center
    @Operation(summary = "Create collection center",
            description = "Registers a new food collection center.")
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<CollectionCenter> createCollectionCenter(
            @Valid @RequestBody CollectionCenter request) {

        CollectionCenter response =
                collectionCenterService.createCollectionCenter(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get All Collection Centers
    @Operation(summary = "Get all collection centers",
            description = "Retrieves all registered food collection centers.")
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<CollectionCenter>> getAllCollectionCenters() {

        List<CollectionCenter> response =
                collectionCenterService.getAllCollectionCenters();

        return ResponseEntity.ok(response);
    }

    // Get Collection Center By ID
    @Operation(summary = "Get collection center by ID",
            description = "Retrieves collection center details using its ID.")
    @PreAuthorize("hasAnyRole('ADMIN', 'COLLECTION_CENTER')")
    @GetMapping("/{id}")
    public ResponseEntity<CollectionCenter> getCollectionCenterById(
            @PathVariable int id) {

        CollectionCenter response =
                collectionCenterService.getCollectionCenterById(id);

        return ResponseEntity.ok(response);
    }

    // Update Collection Center
    @Operation(summary = "Update collection center",
            description = "Updates the details of an existing collection center.")
    @PreAuthorize("hasAnyRole('ADMIN', 'COLLECTION_CENTER')")
    @PutMapping("/{id}")
    public ResponseEntity<CollectionCenter> updateCollectionCenter(
            @PathVariable int id,
            @Valid @RequestBody CollectionCenter request) {

        CollectionCenter response =
                collectionCenterService.updateCollectionCenter(id, request);

        return ResponseEntity.ok(response);
    }

    // Delete Collection Center
    @Operation(summary = "Delete collection center",
            description = "Deletes an existing collection center.")
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCollectionCenter(
            @PathVariable int id) {

        collectionCenterService.deleteCollectionCenter(id);

        return ResponseEntity.noContent().build();
    }
}
