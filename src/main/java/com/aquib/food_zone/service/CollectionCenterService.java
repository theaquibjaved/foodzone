package com.aquib.food_zone.service;

import com.aquib.food_zone.entity.CollectionCenter;
import com.aquib.food_zone.repository.CollectionCenterRepository;
import org.springframework.stereotype.Service;

@Service
public class CollectionCenterService {
    private final CollectionCenterRepository collectionCenterRepository;

    public CollectionCenterService(CollectionCenterRepository collectionCenterRepository) {
        this.collectionCenterRepository = collectionCenterRepository;
    }

    public CollectionCenter createCollectionCenter(CollectionCenter collectionCenter){
        return collectionCenterRepository.save(collectionCenter);
    }


    public List<CollectionCenter> getAllCollectionCenters() {
        return collectionCenterRepository.findAll();
    }

    public CollectionCenter getCollectionCenterById(int id) {
        return collectionCenterRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Collection Center not found: " + id));
    }

    public CollectionCenter updateCollectionCenter(
            int id, CollectionCenter request) {

        CollectionCenter existing = getCollectionCenterById(id);

        existing.setName(request.getName());
        existing.setCity(request.getCity());
        existing.setAddress(request.getAddress());
        existing.setCapacityInKg(request.getCapacityInKg());
        existing.setOccupiedCapacityInKg(request.getOccupiedCapacityInKg());

        return collectionCenterRepository.save(existing);
    }

    public void deleteCollectionCenter(int id) {
        CollectionCenter existing = getCollectionCenterById(id);
        collectionCenterRepository.delete(existing);
    }

}
