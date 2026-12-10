package com.aquib.food_zone.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FoodDonationService {

    private final DonorService donorService;
}
