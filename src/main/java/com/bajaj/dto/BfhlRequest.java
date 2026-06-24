package com.bajaj.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Request DTO for BFHL API endpoint
 * Accepts a list of string data elements
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BfhlRequest {

    @JsonProperty("data")
    private List<String> data;

}
