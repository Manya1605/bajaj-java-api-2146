package com.bajaj.service;

import com.bajaj.dto.BfhlRequest;
import com.bajaj.dto.BfhlResponse;

/**
 * Service interface for BFHL API operations
 */
public interface BfhlService {

    /**
     * Process the BFHL request and generate response
     *
     * @param request BfhlRequest containing the data array
     * @return BfhlResponse with processed data
     */
    BfhlResponse processBfhl(BfhlRequest request);

}
