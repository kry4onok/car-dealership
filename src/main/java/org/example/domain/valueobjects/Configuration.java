package org.example.domain.valueobjects;

import org.example.domain.enums.NodeType;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

public final class Configuration {

    private final CarModelId modelId;
    private final EnumMap<NodeType, OptionId> selectedOptions;

    public Configuration(CarModelId modelId, Map<NodeType, OptionId> selectedOptions) {
        this.modelId = Objects.requireNonNull(modelId, "modelId cannot be null");
        Objects.requireNonNull(selectedOptions, "selectedOptions cannot be null");

        this.selectedOptions = new EnumMap<>(NodeType.class);
        selectedOptions.forEach((node, option) -> {
            Objects.requireNonNull(node, "nodeType cannot be null");
            Objects.requireNonNull(option, "optionId cannot be null");
            this.selectedOptions.put(node, option);
        });
    }

    public static Configuration empty(CarModelId modelId) {
        return new Configuration(modelId, Map.of());
    }

    public CarModelId modelId() {
        return modelId;
    }

    public Configuration withOption(NodeType nodeType, OptionId optionId) {
        Objects.requireNonNull(nodeType, "nodeType cannot be null");
        Objects.requireNonNull(optionId, "optionId cannot be null");

        EnumMap<NodeType, OptionId> copy = new EnumMap<>(this.selectedOptions);
        copy.put(nodeType, optionId);
        return new Configuration(modelId, copy);
    }

    public Map<NodeType, OptionId> asMap() {
        return Map.copyOf(selectedOptions);
    }

    public OptionId get(NodeType nodeType) {
        return selectedOptions.get(nodeType);
    }
}