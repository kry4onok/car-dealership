package org.example.domain.valueobjects;

import org.example.domain.exception.DomainValidationException;

import java.util.Objects;

public record Login(String value) {

    public Login {
        Objects.requireNonNull(value, "Login cannot be null");

        if (value.isBlank()) {
            throw new DomainValidationException("Login cannot be blank");
        }
        if (value.length() < 3 || value.length() > 20) {
            throw new DomainValidationException("Login must be between 3 and 20 symbols");
        }
    }
}