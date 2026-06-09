package org.example.infrastructure.jpa.repository;

import org.example.domain.enums.NodeType;
import org.example.infrastructure.jpa.entity.ComponentOptionJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SpringDataComponentOptionJpaRepository extends JpaRepository<ComponentOptionJpaEntity, UUID> {

    Optional<ComponentOptionJpaEntity> findByIdAndRemovedFalse(UUID id);

    @Query("""
            select o
            from ComponentOptionJpaEntity o
            join o.compatibleCarModelIds m
            where o.removed = false
              and o.nodeType = :nodeType
              and m = :modelId
            """)
    List<ComponentOptionJpaEntity> findCompatibleOptions(@Param("modelId") UUID modelId, @Param("nodeType") NodeType nodeType);
}

