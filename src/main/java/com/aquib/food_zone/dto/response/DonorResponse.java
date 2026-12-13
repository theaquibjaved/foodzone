package com.aquib.food_zone.dto.response;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"id", "name", "city"})
public class DonorResponse {
    public int id;
    public String name;
    public String city;
}
