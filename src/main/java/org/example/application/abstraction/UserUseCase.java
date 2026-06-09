package org.example.application.abstraction;

import org.example.application.dto.request.CreateUserCommand;
import org.example.application.dto.request.UpdateUserCommand;
import org.example.application.dto.response.UserResponse;

import java.util.List;
import java.util.UUID;

public interface UserUseCase {

    UserResponse create(CreateUserCommand command);

    UserResponse update(UpdateUserCommand command);

    UserResponse getById(UUID userId);

    List<UserResponse> getAll();

    void delete(UUID userId);
}

