package org.example.domain.security;

import org.example.domain.valueobjects.PasswordHash;
import org.example.domain.valueobjects.Password;

public interface PasswordHasher {
    PasswordHash hash(Password password);
    boolean matches(Password password, PasswordHash hash);
}