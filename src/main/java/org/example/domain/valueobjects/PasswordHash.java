package org.example.domain.valueobjects;

import org.example.domain.exception.DomainValidationException;

import java.util.Objects;

public record PasswordHash(String value) {

    public PasswordHash{
        Objects.requireNonNull(value, "PasswordHash cannot be null");

        if (value.isBlank()){
            throw new DomainValidationException("PasswordHash cannot be blank");
        }
    }

    @Override
    public String toString() { return "********"; }
}
