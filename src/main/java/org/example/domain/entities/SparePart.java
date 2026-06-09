package org.example.domain.entities;

import lombok.Getter;
import org.example.domain.exception.DomainValidationException;
import org.example.domain.valueobjects.CarModelId;
import org.example.domain.valueobjects.Money;
import org.example.domain.valueobjects.SparePartId;

import java.util.Objects;
import java.util.Set;

public class SparePart {

    @Getter
    private final SparePartId id;

    @Getter
    private final String name;

    @Getter
    private Money price;

    private final Set<CarModelId> compatibleModels;

    public SparePart(SparePartId id, String name, Money price, Set<CarModelId> compatibleModels) {
        this.id = Objects.requireNonNull(id, "SparePart.id cannot be null");

        Objects.requireNonNull(name, "SparePart.name cannot be null");
        if (name.isBlank()) throw new DomainValidationException("SparePart.name cannot be blank");
        this.name = name;

        this.price = Objects.requireNonNull(price, "SparePart.price cannot be null");

        Objects.requireNonNull(compatibleModels, "SparePart.compatibleModels cannot be null");
        if (compatibleModels.isEmpty()) {
            throw new DomainValidationException("SparePart.compatibleModels must not be empty");
        }
        this.compatibleModels = Set.copyOf(compatibleModels);
    }

    public Set<CarModelId> compatibleModels() {
        return Set.copyOf(compatibleModels);
    }

    public Set<CarModelId> getCompatibleModels() {
        return compatibleModels();
    }

    public boolean isCompatibleWith(CarModelId modelId) {
        Objects.requireNonNull(modelId, "modelId cannot be null");
        return compatibleModels.contains(modelId);
    }
}
