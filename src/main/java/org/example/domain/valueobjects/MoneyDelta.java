package org.example.domain.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

public record MoneyDelta(BigDecimal value) {

    public MoneyDelta {
        Objects.requireNonNull(value, "MoneyDelta value cannot be null");
    }
}
