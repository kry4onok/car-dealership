package org.example.infrastructure.inmemory;

import org.example.domain.entities.ComponentOption;
import org.example.domain.enums.NodeType;
import org.example.domain.exception.DomainValidationException;
import org.example.domain.repository.OptionCatalog;
import org.example.domain.valueobjects.CarModelId;
import org.example.domain.valueobjects.OptionId;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
@Profile("inmemory")
public class InMemoryOptionCatalog implements OptionCatalog {

    private final Map<OptionId, ComponentOption> byId = new HashMap<>();
    private final EnumMap<NodeType, List<ComponentOption>> byNode = new EnumMap<>(NodeType.class);

    public void add(ComponentOption option) {
        byId.put(option.getId(), option);
        byNode.computeIfAbsent(option.getNodeType(), k -> new ArrayList<>()).add(option);
    }

    @Override
    public ComponentOption get(OptionId id) {
        ComponentOption opt = byId.get(id);
        if (opt == null) throw new DomainValidationException("Unknown optionId: " + id.value());
        return opt;
    }

    @Override
    public List<ComponentOption> optionsFor(CarModelId modelId, NodeType nodeType) {
        return byNode.getOrDefault(nodeType, List.of()).stream()
                .filter(o -> o.isCompatibleWith(modelId))
                .toList();
    }
}
