package com.aquib.food_zone.repository;

import com.aquib.food_zone.entity.Donor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DonorRepository extends JpaRepository<Donor, Integer> {
    Page<Donor> findByCityIgnoreCase(String city, Pageable pageable);
    Page<Donor> findByNameContainingIgnoreCase(String name, Pageable pageable);
    Page<Donor> findByNameAndCityIgnoreCase(String name, String city, Pageable pageable);
    Optional<Donor> findByUserEmail(String email);
}
