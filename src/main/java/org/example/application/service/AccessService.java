package org.example.application.service;

import org.example.domain.entities.User;
import org.example.domain.enums.Role;
import org.example.domain.exception.DomainValidationException;
import org.example.domain.exception.EntityNotFoundException;
import org.example.domain.repository.UserRepository;
import org.example.domain.valueobjects.UserId;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class AccessService {

    private final UserRepository userRepository;

    public AccessService(UserRepository userRepository) {
        this.userRepository = Objects.requireNonNull(userRepository);
    }

    public User requireUser(UserId userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
    }

    public User requireRole(UserId userId, Role role) {
        User user = requireUser(userId);
        if (!user.is(role)) {
            throw new DomainValidationException("User is not allowed");
        }
        return user;
    }

    public User requireAnyRole(UserId userId, Role... roles) {
        User user = requireUser(userId);

        for (Role role : roles) {
            if (user.is(role)) {
                return user;
            }
        }

        throw new DomainValidationException("User is not allowed");
    }
}
