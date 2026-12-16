package com.aquib.food_zone;

import com.aquib.food_zone.entity.Donor;
import com.aquib.food_zone.exception.ConflictException;
import com.aquib.food_zone.exception.DonorNotFoundException;
import com.aquib.food_zone.repository.DonorRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@ActiveProfiles("dev")
@Transactional
class FoodZoneApplicationTests {

	@Autowired
	private DonorRepository donorRepository;

	@Test
	void testSaveDonor(){
		Donor donor = new Donor();
		donor.setName("Integration Test Donor");
		donor.setCity("Lucknow");

		Donor savedDonor = donorRepository.save(donor);
		Donor retrievedDonor = donorRepository.findById(savedDonor.getId())
				.orElseThrow();

		assertNotNull(retrievedDonor);

		assertEquals(donor.getName(), retrievedDonor.getName());
		assertEquals(donor.getCity(), retrievedDonor.getCity());
	}

	@Test
	void contextLoads() {
	}

}
