package org.example.domain.valueobjects;

import org.example.domain.exception.DomainValidationException;

import java.math.BigDecimal;
import java.util.Objects;

public record Money(BigDecimal value) {

    public Money {
        Objects.requireNonNull(value, "Money value cannot be null");

        if (value.compareTo(BigDecimal.ZERO) < 0) {
            throw new DomainValidationException("Money value cannot be negative");
        }
    }

    public Money add(Money other) {
        return new Money(this.value.add(other.value));
    }

    public Money subtract(Money other) {
        if (this.value.compareTo(other.value) < 0) {
            throw new DomainValidationException("Resulting money value cannot be negative");
        }
        return new Money(this.value.subtract(other.value));
    }

    public int compareTo(Money other) {
        Objects.requireNonNull(other, "Money cannot be null");
        return this.value.compareTo(other.value);
    }
}
