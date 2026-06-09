package org.example.infrastructure.inmemory;

import org.example.domain.entities.User;
import org.example.domain.enums.Role;
import org.example.domain.repository.UserRepository;
import org.example.domain.valueobjects.Login;
import org.example.domain.valueobjects.UserId;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
@Profile("inmemory")
public class InMemoryUserRepository implements UserRepository {

    private final Map<UserId, User> storage = new ConcurrentHashMap<>();

    @Override
    public Optional<User> findById(UserId id) {
        if (id == null) return Optional.empty();
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Optional<User> findByLogin(Login login) {
        if (login == null) return Optional.empty();
        return storage.values().stream()
                .filter(user -> login.equals(user.getLogin()))
                .findFirst();
    }

    @Override
    public List<User> findAll() {
        return storage.values().stream().toList();
    }

    @Override
    public List<User> findByRole(Role role) {
        if (role == null) return List.of();
        return storage.values().stream()
                .filter(user -> user.is(role))
                .toList();
    }

    @Override
    public void save(User user) {
        storage.put(user.getId(), user);
    }

    @Override
    public void deleteById(UserId id) {
        storage.remove(id);
    }

    @Override
    public boolean existsById(UserId id) {
        return id != null && storage.containsKey(id);
    }
}
