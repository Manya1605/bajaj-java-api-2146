package com.bajaj.service;

import com.bajaj.dto.BfhlRequest;
import com.bajaj.dto.BfhlResponse;
import com.bajaj.exception.BfhlException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Service Implementation for BFHL API operations
 * Handles the core business logic for data processing
 */
@Slf4j
@Service
public class BfhlServiceImpl implements BfhlService {

    // User details - hardcoded as per requirements
    private static final String USER_ID = "manya_16052005";
    private static final String EMAIL = "manya2146.be23@chitkara.edu.in";
    private static final String ROLL_NUMBER = "2310992146";

    /**
     * Process BFHL request and return categorized response
     */
    @Override
    public BfhlResponse processBfhl(BfhlRequest request) {
        log.info("Processing BFHL request with data: {}", request.getData());

        try {
            if (request == null || request.getData() == null) {
                throw new BfhlException("Request data cannot be null");
            }

            List<String> oddNumbers = new ArrayList<>();
            List<String> evenNumbers = new ArrayList<>();
            List<String> alphabets = new ArrayList<>();
            List<String> specialCharacters = new ArrayList<>();
            long sum = 0;

            // Process each element in the data array
            for (String element : request.getData()) {
                if (element == null || element.trim().isEmpty()) {
                    continue;
                }

                element = element.trim();

                // Check if element is a number
                if (isNumeric(element)) {
                    long number = Long.parseLong(element);
                    sum += number;

                    if (number % 2 == 0) {
                        evenNumbers.add(element);
                    } else {
                        oddNumbers.add(element);
                    }
                }
                // Check if element is an alphabet
                else if (isAlphabet(element)) {
                    alphabets.add(element.toUpperCase());
                }
                // Otherwise it's a special character
                else {
                    specialCharacters.add(element);
                }
            }

            // Create concat_string
            String concatString = createConcatString(alphabets);

            // Build and return response
            BfhlResponse response = BfhlResponse.builder()
                    .isSuccess(true)
                    .userId(USER_ID)
                    .email(EMAIL)
                    .rollNumber(ROLL_NUMBER)
                    .oddNumbers(oddNumbers)
                    .evenNumbers(evenNumbers)
                    .alphabets(alphabets)
                    .specialCharacters(specialCharacters)
                    .sum(String.valueOf(sum))
                    .concatString(concatString)
                    .build();

            log.info("BFHL request processed successfully");
            return response;

        } catch (BfhlException ex) {
            log.error("BFHL processing failed: {}", ex.getMessage());
            throw ex;
        } catch (Exception ex) {
            log.error("Unexpected error during BFHL processing: ", ex);
            throw new BfhlException("Error processing BFHL request: " + ex.getMessage());
        }
    }

    /**
     * Check if a string is numeric (including negative numbers)
     */
    private boolean isNumeric(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            Long.parseLong(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Check if a string contains only alphabetic characters
     */
    private boolean isAlphabet(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return str.matches("[a-zA-Z]+");
    }

    /**
     * Create concat_string by:
     * 1. Combining all alphabets
     * 2. Reversing the combined string
     * 3. Applying alternating capitalization (index 0=uppercase, 1=lowercase, etc.)
     */
    private String createConcatString(List<String> alphabets) {
        if (alphabets.isEmpty()) {
            return "";
        }

        // Step 1: Combine all alphabets
        StringBuilder combined = new StringBuilder();
        for (String alphabet : alphabets) {
            combined.append(alphabet);
        }

        // Step 2: Reverse the combined string
        String reversed = combined.reverse().toString();

        // Step 3: Apply alternating capitalization
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < reversed.length(); i++) {
            char ch = reversed.charAt(i);
            if (i % 2 == 0) {
                // Even indices (0, 2, 4, ...) should be uppercase
                result.append(Character.toUpperCase(ch));
            } else {
                // Odd indices (1, 3, 5, ...) should be lowercase
                result.append(Character.toLowerCase(ch));
            }
        }

        return result.toString();
    }

}
