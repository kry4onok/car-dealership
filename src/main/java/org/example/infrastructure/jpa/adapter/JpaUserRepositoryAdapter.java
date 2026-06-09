package org.example.infrastructure.jpa.adapter;

import org.example.domain.entities.User;
import org.example.domain.enums.Role;
import org.example.domain.repository.UserRepository;
import org.example.domain.valueobjects.Login;
import org.example.domain.valueobjects.UserId;
import org.example.infrastructure.jpa.entity.UserJpaEntity;
import org.example.infrastructure.jpa.mapper.UserJpaMapper;
import org.example.infrastructure.jpa.repository.SpringDataUserJpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaUserRepositoryAdapter implements UserRepository {

    private final SpringDataUserJpaRepository repository;
    private final UserJpaMapper mapper;

    public JpaUserRepositoryAdapter(SpringDataUserJpaRepository repository, UserJpaMapper mapper) {
        this.repository = Objects.requireNonNull(repository, "repository cannot be null");
        this.mapper = Objects.requireNonNull(mapper, "mapper cannot be null");
    }

    @Override
    public Optional<User> findById(UserId id) {
        if (id == null) return Optional.empty();
        return repository.findByIdAndRemovedFalse(id.value()).map(mapper::toDomain);
    }

    @Override
    public Optional<User> findByLogin(Login login) {
        if (login == null) return Optional.empty();
        return repository.findByLoginAndRemovedFalse(login.value()).map(mapper::toDomain);
    }

    @Override
    public List<User> findAll() {
        return repository.findAllByRemovedFalse().stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<User> findByRole(Role role) {
        if (role == null) return List.of();
        return repository.findAllByRoleAndRemovedFalse(role).stream().map(mapper::toDomain).toList();
    }

    @Override
    @Transactional
    public void save(User user) {
        Objects.requireNonNull(user, "user cannot be null");

        UserJpaEntity entity = mapper.toEntity(user);
        entity.setRemoved(false);
        repository.save(entity);
    }

    @Override
    @Transactional
    public void deleteById(UserId id) {
        if (id == null) return;

        UUID uuid = id.value();
        repository.findById(uuid).ifPresent(entity -> {
            entity.setRemoved(true);
            repository.save(entity);
        });
    }

    @Override
    public boolean existsById(UserId id) {
        return id != null && repository.existsByIdAndRemovedFalse(id.value());
    }
}

