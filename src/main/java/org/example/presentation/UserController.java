package org.example.presentation;

import jakarta.validation.Valid;
import org.example.application.abstraction.UserUseCase;
import org.example.application.dto.request.CreateUserCommand;
import org.example.application.dto.request.UpdateUserCommand;
import org.example.application.dto.response.UserResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserUseCase userUseCase;

    public UserController(UserUseCase userUseCase) {
        this.userUseCase = userUseCase;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponse create(@RequestBody @Valid CreateUserCommand command) {
        return userUseCase.create(command);
    }

    @PutMapping
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponse update(@RequestBody @Valid UpdateUserCommand command) {
        return userUseCase.update(command);
    }

    @GetMapping("/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponse getById(@PathVariable UUID userId) {
        return userUseCase.getById(userId);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserResponse> getAll() {
        return userUseCase.getAll();
    }

    @DeleteMapping("/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable UUID userId) {
        userUseCase.delete(userId);
    }
}

