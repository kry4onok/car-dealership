package org.example.infrastructure.security;

import org.example.domain.enums.Role;
import org.example.domain.exception.DomainValidationException;
import org.example.domain.valueobjects.UserId;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class CurrentUserProvider {

    public UserId currentUserId() {
        Authentication authentication = requireAuthentication();

        try {
            return new UserId(UUID.fromString(authentication.getName()));
        } catch (IllegalArgumentException ex) {
            throw new DomainValidationException("Authenticated principal is not a valid UUID");
        }
    }

    public boolean hasRole(Role role) {
        String expectedAuthority = "ROLE_" + role.name();
        return currentAuthorities().contains(expectedAuthority);
    }

    public boolean hasAnyRole(Role... roles) {
        for (Role role : roles) {
            if (hasRole(role)) {
                return true;
            }
        }
        return false;
    }

    private Authentication requireAuthentication() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new DomainValidationException("User is not authenticated");
        }
        return authentication;
    }

    private Set<String> currentAuthorities() {
        return requireAuthentication().getAuthorities().stream()
                .filter(Objects::nonNull)
                .map(authority -> authority.getAuthority())
                .collect(Collectors.toSet());
    }
}

