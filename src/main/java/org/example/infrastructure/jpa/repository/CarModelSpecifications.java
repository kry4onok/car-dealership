package org.example.infrastructure.jpa.repository;

import org.example.domain.enums.NodeType;
import org.example.infrastructure.jpa.entity.CarModelJpaEntity;
import org.springframework.data.jpa.domain.Specification;

import java.util.Set;

public final class CarModelSpecifications {

    private CarModelSpecifications() {
    }

    public static Specification<CarModelJpaEntity> notRemoved() {
        return (root, query, cb) -> cb.isFalse(root.get("removed"));
    }

    public static Specification<CarModelJpaEntity> brandEquals(String brand) {
        if (brand == null || brand.isBlank()) {
            return null;
        }
        return (root, query, cb) -> cb.equal(cb.lower(root.get("brand")), brand.trim().toLowerCase());
    }

    public static Specification<CarModelJpaEntity> hasAllNodes(Set<NodeType> nodes) {
        if (nodes == null || nodes.isEmpty()) {
            return null;
        }
        return (root, query, cb) -> {
            query.distinct(true);
            return cb.and(nodes.stream()
                    .map(node -> cb.isMember(node, root.get("requiredNodes")))
                    .toArray(jakarta.persistence.criteria.Predicate[]::new));
        };
    }
}
