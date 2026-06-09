package org.example.application.service;

import org.example.domain.entities.CarModel;
import org.example.domain.entities.ComponentOption;
import org.example.domain.enums.NodeType;
import org.example.domain.exception.DomainValidationException;
import org.example.domain.exception.IncompatibleComponentException;
import org.example.domain.repository.OptionCatalog;
import org.example.domain.valueobjects.Configuration;
import org.example.domain.valueobjects.Money;
import org.example.domain.valueobjects.OptionId;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Objects;

@Service
public final class CarConfigurator {

    public Configuration baseConfiguration(CarModel model) {
        Objects.requireNonNull(model, "model cannot be null");
        return new Configuration(model.getId(), model.getBaseOptions());
    }

    public Money calculateFinalPrice(CarModel model, Configuration config, OptionCatalog catalog) {
        Objects.requireNonNull(model, "model cannot be null");
        Objects.requireNonNull(config, "config cannot be null");
        Objects.requireNonNull(catalog, "catalog cannot be null");

        if (!model.getId().equals(config.modelId())) {
            throw new DomainValidationException("Configuration modelId does not match CarModel id");
        }

        Map<NodeType, OptionId> selected = config.asMap();


        for (NodeType node : model.getRequiredNodes()) {
            if (!selected.containsKey(node)) {
                throw new DomainValidationException("Missing required node: " + node);
            }
        }


        BigDecimal total = model.getBasePrice().value();

        for (Map.Entry<NodeType, OptionId> entry : selected.entrySet()) {
            NodeType node = entry.getKey();
            OptionId optionId = entry.getValue();

            ComponentOption option = catalog.get(optionId);

            if (option.getNodeType() != node) {
                throw new DomainValidationException(
                        "Option nodeType mismatch. Expected " + node + " but was " + option.getNodeType()
                );
            }

            if (!option.isCompatibleWith(model.getId())) {
                throw new IncompatibleComponentException(
                        "Option '" + option.getName() + "' is not compatible with model " + model.getId().value()
                );
            }

            total = total.add(option.getDeltaPrice().value());
        }

        return new Money(total);
    }
}
