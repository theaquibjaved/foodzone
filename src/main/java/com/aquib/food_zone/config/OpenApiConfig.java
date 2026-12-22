package com.aquib.food_zone.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@OpenAPIDefinition(
        info = @Info(title = "Food Zone API", version = "1.0"),
        security = @SecurityRequirement(name = "bearerAuth"),
        tags = {
                @Tag(name = "Authentication", description = "APIs for user registration and authentication"),
                @Tag(name = "Donors", description = "APIs for managing donor information and profiles"),
                @Tag(name = "Collection Centers", description = "APIs for managing food collection centers"),
                @Tag(name = "Donation Batches", description = "APIs for managing food donations")
        }
)
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT"
)
public class OpenApiConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        System.out.println("CUSTOM OPENAPI CONFIG LOADED");
        return new OpenAPI()
                .servers(List.of(new Server()
                                .url("https://foodzone-production.up.railway.app")
                                .description("Production Server")
                ));
    }
}