package com.example.ddd.domain.exception;

public class TakeOffNotAllowedException extends DomainValidationException {
    public TakeOffNotAllowedException(String message) {
        super(message);
    }
}
