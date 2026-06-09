package org.example.application.dto.response;

import org.example.domain.enums.Role;

import java.util.UUID;
import java.util.Set;

public record UserResponse(
        UUID userId,
        String login,
        Set<Role> roles
) {
}