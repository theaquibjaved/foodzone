
package com.aquib.food_zone.controller;

import com.aquib.food_zone.dto.request.DonationBatchRequest;
import com.aquib.food_zone.dto.response.DonationBatchResponse;
import com.aquib.food_zone.enums.Role;
import com.aquib.food_zone.security.CustomUserDetails;
import com.aquib.food_zone.service.DonationBatchService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.method.annotation.AuthenticationPrincipalArgumentResolver;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class DonationBatchControllerTest {

    private MockMvc mockMvc;

    private DonationBatchService donationBatchService;

    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        donationBatchService = mock(DonationBatchService.class);
        objectMapper = new ObjectMapper();

        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();

        DonationBatchController controller =
                new DonationBatchController(donationBatchService);

        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setValidator(validator)
                .setCustomArgumentResolvers(
                        new AuthenticationPrincipalArgumentResolver())
                .build();

        // Set authenticated DONOR for the controller test
        CustomUserDetails userDetails = mock(CustomUserDetails.class);
        when(userDetails.getUsername()).thenReturn("ashar@example.com");
        when(userDetails.getUser()).thenReturn(createDonorUser());

        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities())
        );
    }

    @Test
    void shouldCreateDonationBatchSuccessfully() throws Exception {

        String requestJson = """
                {
                    "foodType": "Vegetables",
                    "weightInKg": 20,
                    "expiryDate": "2026-12-25"
                }
                """;

        when(donationBatchService.createDonationBatch(
                any(DonationBatchRequest.class),
                eq("ashar@example.com"),
                eq(Role.DONOR)
        )).thenReturn(mock(DonationBatchResponse.class));

        mockMvc.perform(post("/api/donation-batches")
                        .contentType("application/json")
                        .content(requestJson))
                .andExpect(status().isCreated());

        verify(donationBatchService).createDonationBatch(
                any(DonationBatchRequest.class),
                eq("ashar@example.com"),
                eq(Role.DONOR)
        );
    }

    @Test
    void shouldReturnBadRequestForInvalidDonationRequest() throws Exception {

        String requestJson = """
                {
                    "foodType": "",
                    "weightInKg": 0,
                    "expiryDate": null
                }
                """;

        mockMvc.perform(post("/api/donation-batches")
                        .contentType("application/json")
                        .content(requestJson))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(donationBatchService);
    }

    @org.junit.jupiter.api.AfterEach
    void clearSecurityContext() {
        SecurityContextHolder.clearContext();
    }

    private com.aquib.food_zone.entity.User createDonorUser() {
        com.aquib.food_zone.entity.User user =
                new com.aquib.food_zone.entity.User();
        user.setRole(Role.DONOR);
        return user;
    }
}
