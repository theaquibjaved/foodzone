package com.aquib.food_zone.dto.response;

import com.aquib.food_zone.enums.Role;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonPropertyOrder({
        "accessToken",
        "tokenType",
        "userId",
        "name",
        "email",
        "role"
})
public class LoginResponse {

    private String accessToken;

    private int userId;

    private String name;

    private String email;

    private Role role;
}
