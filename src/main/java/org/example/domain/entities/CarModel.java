package org.example.domain.entities;

import lombok.Getter;
import org.example.domain.enums.BodyType;
import org.example.domain.enums.DriveType;
import org.example.domain.enums.NodeType;
import org.example.domain.exception.DomainValidationException;
import org.example.domain.valueobjects.CarModelId;
import org.example.domain.valueobjects.EngineCharacteristics;
import org.example.domain.valueobjects.Money;
import org.example.domain.valueobjects.OptionId;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;


public final class CarModel {

    @Getter
    private final CarModelId id;

    @Getter
    private final Money basePrice;

    @Getter
    private final String brand;

    @Getter
    private final int modelYear;

    @Getter
    private final String equipment;

    @Getter
    private final  String name;

    @Getter
    private final  BodyType bodyType;

    @Getter
    private final  EngineCharacteristics engineCharacteristics;

    @Getter
    private final  DriveType driveType;

    private final EnumSet<NodeType> requiredNodes;

    private final EnumMap<NodeType, OptionId> baseOptions;


    public CarModel(CarModelId id, Money basePrice, String brand, int modelYear, String equipment, String name,
                    BodyType bodyType, EngineCharacteristics engineCharacteristics, DriveType driveType,
                    EnumSet<NodeType> requiredNodes, EnumMap<NodeType, OptionId> baseOptions) {

        this.id = Objects.requireNonNull(id, "CarModelId cannot be null");
        this.basePrice = Objects.requireNonNull(basePrice, "Base price cannot be null");
        this.brand = requireNonBlank(brand, "Brand cannot be null or blank");

        if(modelYear < 1886 || modelYear > 2100 ) { //Проверить на адекватные границы
            throw new DomainValidationException("Model year must be between 1886 and 2100");
        }
        this.modelYear = modelYear;

        this.equipment = requireNonBlank(equipment, "Equipment cannot be null or blank");
        this.name = requireNonBlank(name, "Name cannot be null or blank");
        this.bodyType = Objects.requireNonNull(bodyType, "Body type cannot be null");
        this.engineCharacteristics = Objects.requireNonNull(engineCharacteristics, "Engine characteristics cannot be null");
        this.driveType = Objects.requireNonNull(driveType, "Drive type cannot be null");
        this.requiredNodes = Objects.requireNonNull(requiredNodes, "Required nodes set cannot be null");
        this.baseOptions = Objects.requireNonNull(baseOptions, "Base options map cannot be null");

        for (NodeType node : this.requiredNodes) {
            if (!this.baseOptions.containsKey(node)) {
                throw new DomainValidationException("Base options must contain required node: " + node);
            }
        }
    }

    public Set<NodeType> getRequiredNodes() {
        return EnumSet.copyOf(requiredNodes);
    }

    public EnumMap<NodeType, OptionId> getBaseOptions() {
        return new EnumMap<>(baseOptions);
    }

    private static String requireNonBlank(String s, String field) {
        if (s == null || s.isBlank()) throw new DomainValidationException(field);
        return s.trim();
    }
}
