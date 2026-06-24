package com.bajaj.exception;

/**
 * Custom exception for BFHL API errors
 */
public class BfhlException extends RuntimeException {

    public BfhlException(String message) {
        super(message);
    }

    public BfhlException(String message, Throwable cause) {
        super(message, cause);
    }

}
