package org.example.domain.repository;

import org.example.domain.entities.ComponentOption;
import org.example.domain.enums.NodeType;
import org.example.domain.valueobjects.CarModelId;
import org.example.domain.valueobjects.OptionId;

import java.util.List;

public interface OptionCatalog {
    ComponentOption get(OptionId id);
    List<ComponentOption> optionsFor(CarModelId modelId, NodeType nodeType);
}