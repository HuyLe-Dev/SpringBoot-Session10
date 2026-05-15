package com.example.session10.exception;

public class DuplicateResourceException extends RuntimeException {
    public DuplicateResourceException(String messString) {
        super(messString);
    }
}
