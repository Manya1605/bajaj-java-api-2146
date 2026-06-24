package com.bajaj.service;

import com.bajaj.dto.BfhlRequest;
import com.bajaj.dto.BfhlResponse;
import com.bajaj.exception.BfhlException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit Test Cases for BfhlServiceImpl
 */
@SpringBootTest
@DisplayName("BFHL Service Tests")
class BfhlServiceImplTest {

    @Autowired
    private BfhlService bfhlService;

    private BfhlRequest testRequest;

    @BeforeEach
    void setUp() {
        testRequest = new BfhlRequest();
    }

    @Test
    @DisplayName("Test processing with mixed data types")
    void testProcessBfhlWithMixedData() {
        // Arrange
        testRequest.setData(Arrays.asList("A", "ABCD", "DOE"));

        // Act
        BfhlResponse response = bfhlService.processBfhl(testRequest);

        // Assert
        assertNotNull(response);
        assertTrue(response.getIsSuccess());
        assertEquals("manya_16052005", response.getUserId());
        assertEquals("manya2146.be23@chitkara.edu.in", response.getEmail());
        assertEquals("2310992146", response.getRollNumber());
        assertEquals("0", response.getSum());
        assertNotNull(response.getConcatString());
    }

    @Test
    @DisplayName("Test processing with numbers and alphabets")
    void testProcessBfhlWithNumbersAndAlphabets() {
        // Arrange
        testRequest.setData(Arrays.asList("a", "1", "334", "4", "R", "$"));

        // Act
        BfhlResponse response = bfhlService.processBfhl(testRequest);

        // Assert
        assertNotNull(response);
        assertTrue(response.getIsSuccess());

        // Verify odd and even numbers
        assertTrue(response.getOddNumbers().contains("1"));
        assertTrue(response.getEvenNumbers().contains("334"));
        assertTrue(response.getEvenNumbers().contains("4"));

        // Verify alphabets are uppercase
        assertTrue(response.getAlphabets().contains("A"));
        assertTrue(response.getAlphabets().contains("R"));

        // Verify special characters
        assertTrue(response.getSpecialCharacters().contains("$"));

        // Verify sum
        assertEquals("339", response.getSum()); // 1 + 334 + 4 = 339
    }

    @Test
    @DisplayName("Test concat_string with example from requirements")
    void testConcatStringGeneration() {
        // Arrange - Using example from requirements
        testRequest.setData(Arrays.asList("A", "ABCD", "DOE"));

        // Act
        BfhlResponse response = bfhlService.processBfhl(testRequest);

        // Assert
        assertNotNull(response);
        // Expected: Combined=AABCDDOE, Reversed=EODDCBAA, Result=EoDdCbAa
        assertEquals("EoDdCbAa", response.getConcatString());
    }

    @Test
    @DisplayName("Test with only numbers")
    void testProcessBfhlWithOnlyNumbers() {
        // Arrange
        testRequest.setData(Arrays.asList("1", "2", "3", "4", "5"));

        // Act
        BfhlResponse response = bfhlService.processBfhl(testRequest);

        // Assert
        assertNotNull(response);
        assertTrue(response.getIsSuccess());
        assertEquals(2, response.getOddNumbers().size()); // 1, 3, 5
        assertEquals(2, response.getEvenNumbers().size()); // 2, 4
        assertEquals("15", response.getSum()); // 1+2+3+4+5
        assertEquals("", response.getConcatString()); // No alphabets
    }

    @Test
    @DisplayName("Test with only alphabets")
    void testProcessBfhlWithOnlyAlphabets() {
        // Arrange
        testRequest.setData(Arrays.asList("ABC", "DEF"));

        // Act
        BfhlResponse response = bfhlService.processBfhl(testRequest);

        // Assert
        assertNotNull(response);
        assertTrue(response.getIsSuccess());
        assertEquals(0, response.getOddNumbers().size());
        assertEquals(0, response.getEvenNumbers().size());
        assertEquals("0", response.getSum());
        assertNotNull(response.getConcatString());
        assertTrue(response.getConcatString().length() > 0);
    }

    @Test
    @DisplayName("Test with special characters")
    void testProcessBfhlWithSpecialCharacters() {
        // Arrange
        testRequest.setData(Arrays.asList("@", "#", "$", "%"));

        // Act
        BfhlResponse response = bfhlService.processBfhl(testRequest);

        // Assert
        assertNotNull(response);
        assertTrue(response.getIsSuccess());
        assertEquals(4, response.getSpecialCharacters().size());
        assertEquals(0, response.getOddNumbers().size());
        assertEquals(0, response.getEvenNumbers().size());
        assertEquals("0", response.getSum());
    }

    @Test
    @DisplayName("Test with negative numbers")
    void testProcessBfhlWithNegativeNumbers() {
        // Arrange
        testRequest.setData(Arrays.asList("-5", "-4", "3", "2"));

        // Act
        BfhlResponse response = bfhlService.processBfhl(testRequest);

        // Assert
        assertNotNull(response);
        assertTrue(response.getIsSuccess());
        assertTrue(response.getOddNumbers().contains("-5"));
        assertTrue(response.getOddNumbers().contains("3"));
        assertEquals("-4", response.getEvenNumbers().get(0));
        assertEquals("-4", response.getSum()); // -5 + (-4) + 3 + 2
    }

    @Test
    @DisplayName("Test with empty data list")
    void testProcessBfhlWithEmptyData() {
        // Arrange
        testRequest.setData(Arrays.asList());

        // Act
        BfhlResponse response = bfhlService.processBfhl(testRequest);

        // Assert
        assertNotNull(response);
        assertTrue(response.getIsSuccess());
        assertEquals(0, response.getOddNumbers().size());
        assertEquals(0, response.getEvenNumbers().size());
        assertEquals(0, response.getAlphabets().size());
        assertEquals("0", response.getSum());
    }

    @Test
    @DisplayName("Test with null request data")
    void testProcessBfhlWithNullData() {
        // Arrange
        testRequest.setData(null);

        // Act & Assert
        assertThrows(BfhlException.class, () -> bfhlService.processBfhl(testRequest));
    }

    @Test
    @DisplayName("Test with null request")
    void testProcessBfhlWithNullRequest() {
        // Act & Assert
        assertThrows(BfhlException.class, () -> bfhlService.processBfhl(null));
    }

    @Test
    @DisplayName("Test response metadata")
    void testResponseMetadata() {
        // Arrange
        testRequest.setData(Arrays.asList("A", "1"));

        // Act
        BfhlResponse response = bfhlService.processBfhl(testRequest);

        // Assert
        assertTrue(response.getIsSuccess());
        assertEquals("manya_16052005", response.getUserId());
        assertEquals("manya2146.be23@chitkara.edu.in", response.getEmail());
        assertEquals("2310992146", response.getRollNumber());
    }

    @Test
    @DisplayName("Test with large numbers")
    void testProcessBfhlWithLargeNumbers() {
        // Arrange
        testRequest.setData(Arrays.asList("999999", "1000000"));

        // Act
        BfhlResponse response = bfhlService.processBfhl(testRequest);

        // Assert
        assertNotNull(response);
        assertTrue(response.getIsSuccess());
        assertEquals("1999999", response.getSum());
    }

    @Test
    @DisplayName("Test with mixed case alphabets")
    void testProcessBfhlWithMixedCaseAlphabets() {
        // Arrange
        testRequest.setData(Arrays.asList("aBc", "DeF"));

        // Act
        BfhlResponse response = bfhlService.processBfhl(testRequest);

        // Assert
        assertNotNull(response);
        assertTrue(response.getIsSuccess());
        // All alphabets should be uppercase
        for (String alphabet : response.getAlphabets()) {
            assertEquals(alphabet, alphabet.toUpperCase());
        }
    }

}
