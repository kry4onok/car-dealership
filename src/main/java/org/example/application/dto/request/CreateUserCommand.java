package org.example.application.dto.request;

import org.example.domain.enums.Role;

import java.util.Set;

public record CreateUserCommand(
        String login,
        String password,
        Set<Role> roles
) {
}