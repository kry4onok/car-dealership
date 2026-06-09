package org.example.infrastructure.security;

import org.example.domain.security.PasswordHasher;
import org.example.domain.valueobjects.Password;
import org.example.domain.valueobjects.PasswordHash;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public final class BCryptPasswordHasher implements PasswordHasher {

    private final BCryptPasswordEncoder encoder;

    public BCryptPasswordHasher(int strength){
        this.encoder = new BCryptPasswordEncoder(strength);
    }

    public BCryptPasswordHasher() {
        this(12);
    }

    @Override
    public PasswordHash hash(Password password) {
        return new PasswordHash(encoder.encode(password.value()));
    }

    @Override
    public boolean matches(Password password, PasswordHash hash){
        return encoder.matches(password.value(), hash.value());
    }
}
