package com.espe.sakilarental.security;

import com.espe.sakilarental.entity.User;
import com.espe.sakilarental.exception.UnauthorizedException;
import com.espe.sakilarental.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class AuthenticatedUserProvider {

    private final UserRepository userRepository;

    public AuthenticatedUserProvider(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UnauthorizedException("Usuario autenticado no encontrado"));
    }
}