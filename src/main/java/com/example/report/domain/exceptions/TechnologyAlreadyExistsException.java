package com.example.report.domain.exceptions;

public class TechnologyAlreadyExistsException extends RuntimeException {
    public TechnologyAlreadyExistsException(String message) {
        super(message);
    }
}
