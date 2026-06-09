package org.example.application.dto.request;

import org.example.domain.enums.Role;

import java.util.UUID;
import java.util.Set;

public record UpdateUserCommand(
        UUID userId,
        String login,
        String password,
        Set<Role> roles
) {
}