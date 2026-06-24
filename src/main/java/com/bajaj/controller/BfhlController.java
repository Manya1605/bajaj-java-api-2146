package com.bajaj.controller;

import com.bajaj.dto.BfhlRequest;
import com.bajaj.dto.BfhlResponse;
import com.bajaj.service.BfhlService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for BFHL API endpoint
 * Handles the POST /bfhl request
 */
@Slf4j
@RestController
@RequestMapping("/bfhl")
@Validated
@RequiredArgsConstructor
public class BfhlController {

    private final BfhlService bfhlService;

    /**
     * POST endpoint for BFHL processing
     *
     * @param request BfhlRequest containing the data array
     * @return ResponseEntity containing BfhlResponse
     */
    @PostMapping
    public ResponseEntity<BfhlResponse> processBfhl(@RequestBody BfhlRequest request) {
        log.info("Received BFHL request: {}", request);

        BfhlResponse response = bfhlService.processBfhl(request);

        log.info("BFHL response generated successfully");
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
