package org.example.domain.entities;

import lombok.Getter;
import org.example.domain.enums.Role;
import org.example.domain.valueobjects.Login;
import org.example.domain.valueobjects.PasswordHash;
import org.example.domain.valueobjects.UserId;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;

public class User {

    @Getter
    private final UserId id;

    @Getter
    private final Login login;

    @Getter
    private final Set<Role> roles;

    @Getter
    private final PasswordHash passwordHash;

    public User(UserId id, Login login, Set<Role> roles, PasswordHash passwordHash) {
        this.id = Objects.requireNonNull(id, "User ID cannot be null");
        this.login = Objects.requireNonNull(login, "User login cannot be null");
        Objects.requireNonNull(roles, "User roles cannot be null");
        if (roles.isEmpty()) {
            throw new IllegalArgumentException("User must have at least one role");
        }
        this.roles = Collections.unmodifiableSet(Set.copyOf(roles));
        this.passwordHash = Objects.requireNonNull(passwordHash, "User password hash cannot be null");
    }

    public boolean is(Role role) {
        return this.roles.contains(role);
    }
}
