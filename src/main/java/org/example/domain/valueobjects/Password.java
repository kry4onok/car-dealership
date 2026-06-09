package org.example.domain.valueobjects;

import org.example.domain.exception.DomainValidationException;

import java.util.Objects;

public record Password(String value) {

    public Password {
        Objects.requireNonNull(value, "Password cannot be null");

        if (value.isBlank()){
            throw new DomainValidationException("Password cannot be blank");
        }

        if (value.length() < 8 || value.length() > 32) {
            throw new DomainValidationException("Password must be between 8 and 32 symbols");
        }
    }

    @Override
    public String toString() { return "********"; }
}
