package org.example.infrastructure.jpa.repository;

import org.example.domain.enums.Role;
import org.example.infrastructure.jpa.entity.UserJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SpringDataUserJpaRepository extends JpaRepository<UserJpaEntity, UUID> {

    Optional<UserJpaEntity> findByIdAndRemovedFalse(UUID id);

    Optional<UserJpaEntity> findByLoginAndRemovedFalse(String login);

    List<UserJpaEntity> findAllByRemovedFalse();

    @Query("""
            select distinct u
            from UserJpaEntity u
            join u.roles r
            where u.removed = false and r = :role
            """)
    List<UserJpaEntity> findAllByRoleAndRemovedFalse(@Param("role") Role role);

    boolean existsByIdAndRemovedFalse(UUID id);
}

