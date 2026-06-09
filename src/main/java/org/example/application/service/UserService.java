package org.example.application.service;

import jakarta.transaction.Transactional;
import org.example.application.dto.request.CreateUserCommand;
import org.example.application.dto.request.UpdateUserCommand;
import org.example.application.dto.response.UserResponse;
import org.example.application.mapper.UserMapper;
import org.example.application.abstraction.UserUseCase;
import org.example.domain.entities.User;
import org.example.domain.exception.DomainValidationException;
import org.example.domain.repository.UserRepository;
import org.example.domain.security.PasswordHasher;
import org.example.domain.valueobjects.Login;
import org.example.domain.valueobjects.Password;
import org.example.domain.valueobjects.UserId;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class UserService implements UserUseCase {

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository,
                       PasswordHasher passwordHasher,
                       UserMapper userMapper) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
        this.userMapper = userMapper;
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponse create(CreateUserCommand command) {
        User user = new User(
                UserId.generateId(),
                new Login(command.login()),
                command.roles(),
                passwordHasher.hash(new Password(command.password()))
        );
        userRepository.save(user);

        return userMapper.toResponse(user);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponse update(UpdateUserCommand command) {
        UserId userId = new UserId(command.userId());

        userRepository.findById(userId)
                .orElseThrow(() -> new DomainValidationException("User not found"));

        User user = new User(
                userId,
                new Login(command.login()),
                command.roles(),
                passwordHasher.hash(new Password(command.password()))
        );
        userRepository.save(user);

        return userMapper.toResponse(user);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponse getById(UUID userId) {

        User user = userRepository.findById(new UserId(userId))
                .orElseThrow(() -> new DomainValidationException("User not found"));

        return userMapper.toResponse(user);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserResponse> getAll() {

        return userRepository.findAll()
                .stream()
                .map(userMapper::toResponse)
                .toList();
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(UUID userId) {

        UserId id = new UserId(userId);

        userRepository.findById(id)
                .orElseThrow(() -> new DomainValidationException("User not found"));

        userRepository.deleteById(id);
    }
}
