
package com.aquib.food_zone.controller;

import com.aquib.food_zone.dto.request.DonationBatchRequest;
import com.aquib.food_zone.dto.response.DonationBatchResponse;
import com.aquib.food_zone.entity.User;
import com.aquib.food_zone.enums.Role;
import com.aquib.food_zone.security.CustomUserDetails;
import com.aquib.food_zone.security.CustomUserDetailsService;
import com.aquib.food_zone.security.JwtService;
import com.aquib.food_zone.service.DonationBatchService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.method.annotation.AuthenticationPrincipalArgumentResolver;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DonationBatchController.class )
class DonationBatchControllerTest {

    @MockitoBean
    private DonationBatchService donationBatchService;

    @MockitoBean
    private JwtService jwtService;

    @MockitoBean
    private CustomUserDetailsService customUserDetailsService;

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldCreateDonationBatchSuccessfully() throws Exception {

        User user = new User();
        user.setEmail("ashar@example.com");
        user.setRole(Role.DONOR);

        CustomUserDetails userDetails = new CustomUserDetails(user);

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

        Authentication auth = new UsernamePasswordAuthenticationToken(
                userDetails,
                null,
                userDetails.getAuthorities()
        );

        mockMvc.perform(post("/api/donation-batches")
                        .with(authentication(auth))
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

}
