package org.example.domain.entities;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.example.domain.enums.NodeType;
import org.example.domain.exception.DomainValidationException;
import org.example.domain.valueobjects.CarModelId;
import org.example.domain.valueobjects.MoneyDelta;
import org.example.domain.valueobjects.OptionId;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class ComponentOption {

    @Getter
    @EqualsAndHashCode.Include
    private final OptionId id;

    @Getter
    private final NodeType nodeType;

    @Getter
    private final String name;

    @Getter
    private final MoneyDelta deltaPrice;

    private final Set<CarModelId> compatibleCarModels;

    public ComponentOption(OptionId id, NodeType nodeType, String name, MoneyDelta deltaPrice, Set<CarModelId> compatibleCarModels) {

        this.id = Objects.requireNonNull(id, "OptionId cannot be null");
        this.nodeType = Objects.requireNonNull(nodeType, "OptionId cannot be null");

        if (name == null || name.isBlank()) {
            throw new DomainValidationException("Option name cannot be null or blank");
        }
        this.name = name;

        this.deltaPrice = Objects.requireNonNull(deltaPrice, "OptionId cannot be null");

        Objects.requireNonNull(compatibleCarModels, "Compatible car models set cannot be null");
        this.compatibleCarModels = Collections.unmodifiableSet(new HashSet<>(compatibleCarModels)); //Подумать еще над варнингом
    }

    public boolean isCompatibleWith(CarModelId modelId) {
        Objects.requireNonNull(modelId, "CarModelId cannot be null");
        return compatibleCarModels.contains(modelId);
    }

    public Set<CarModelId> compatibleCarModels() {
        return Set.copyOf(compatibleCarModels);
    }

    public Set<CarModelId> getCompatibleCarModels() {
        return compatibleCarModels();
    }
}
