package org.example.domain.repository;

import org.example.domain.entities.User;
import org.example.domain.enums.Role;
import org.example.domain.valueobjects.Login;
import org.example.domain.valueobjects.UserId;

import java.util.List;
import java.util.Optional;

public interface UserRepository {

    Optional<User> findById(UserId id);

    Optional<User> findByLogin(Login login);

    List<User> findAll();

    List<User> findByRole(Role role);

    void save(User user);

    void deleteById(UserId id);

    boolean existsById(UserId id);
}