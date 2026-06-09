package org.example.infrastructure.jpa.adapter;

import org.example.domain.entities.ComponentOption;
import org.example.domain.enums.NodeType;
import org.example.domain.exception.DomainValidationException;
import org.example.domain.repository.OptionCatalog;
import org.example.domain.valueobjects.CarModelId;
import org.example.domain.valueobjects.OptionId;
import org.example.infrastructure.jpa.mapper.ComponentOptionJpaMapper;
import org.example.infrastructure.jpa.repository.SpringDataComponentOptionJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;

@Repository
public class JpaOptionCatalogAdapter implements OptionCatalog {

    private final SpringDataComponentOptionJpaRepository repository;
    private final ComponentOptionJpaMapper mapper;

    public JpaOptionCatalogAdapter(SpringDataComponentOptionJpaRepository repository, ComponentOptionJpaMapper mapper) {
        this.repository = Objects.requireNonNull(repository, "repository cannot be null");
        this.mapper = Objects.requireNonNull(mapper, "mapper cannot be null");
    }

    @Override
    public ComponentOption get(OptionId id) {
        Objects.requireNonNull(id, "id cannot be null");
        return repository.findByIdAndRemovedFalse(id.value())
                .map(mapper::toDomain)
                .orElseThrow(() -> new DomainValidationException("Unknown optionId: " + id.value()));
    }

    @Override
    public List<ComponentOption> optionsFor(CarModelId modelId, NodeType nodeType) {
        Objects.requireNonNull(modelId, "modelId cannot be null");
        Objects.requireNonNull(nodeType, "nodeType cannot be null");

        return repository.findCompatibleOptions(modelId.value(), nodeType).stream()
                .map(mapper::toDomain)
                .toList();
    }
}

