package org.example.domain.valueobjects;

import org.example.domain.enums.FuelType;
import org.example.domain.exception.DomainValidationException;

import java.util.Objects;

public record EngineCharacteristics(int enginePower, double engineVolume, FuelType fuelType) {

    public EngineCharacteristics {
        Objects.requireNonNull(fuelType, "Fuel type cannot be null");

        if (enginePower <= 0) {
            throw new DomainValidationException("Engine power must be greater than zero");
        }
        if (engineVolume <= 0) {
            throw new DomainValidationException("Engine volume must be greater than zero");
        }
    }
}
