package com.testing1.demo.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@NoArgsConstructor  // <--- Add this
@AllArgsConstructor
public class RecipeDto {
    private String cuisine;
    private String title;
    private String rating; // Catch as String to handle "NaN"

    @JsonProperty("prep_time")
    private String prepTime;

    @JsonProperty("cook_time")
    private String cookTime;

    @JsonProperty("total_time")
    private String totalTime;

    private String description;
    private Map<String, String> nutrients;
    private String serves;
}