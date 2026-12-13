package com.aquib.food_zone.dto.response;

import com.aquib.food_zone.enums.Role;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonPropertyOrder({"id", "name", "email", "role"})
public class UserResponse {
    private int id;
    private String name;
    private String email;
    private Role role;
}
