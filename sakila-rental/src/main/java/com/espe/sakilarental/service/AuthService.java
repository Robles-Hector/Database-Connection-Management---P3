package com.espe.sakilarental.service;

import com.espe.sakilarental.dto.AuthResponse;
import com.espe.sakilarental.dto.LoginRequest;
import com.espe.sakilarental.dto.RegisterRequest;
import com.espe.sakilarental.entity.Role;
import com.espe.sakilarental.entity.User;
import com.espe.sakilarental.exception.BadRequestException;
import com.espe.sakilarental.exception.UnauthorizedException;
import com.espe.sakilarental.repository.RoleRepository;
import com.espe.sakilarental.repository.UserRepository;
import com.espe.sakilarental.security.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthService(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BadRequestException("El nombre de usuario ya está en uso");
        }

        Role userRole = roleRepository.findByRoleName("USER")
                .orElseThrow(() -> new IllegalStateException("Rol USER no existe en la base de datos"));

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(userRole);
        user.setActive(true);

        userRepository.save(user);

        String token = jwtUtil.generateToken(user.getUsername(), userRole.getRoleName());
        return new AuthResponse(token, user.getUsername(), userRole.getRoleName());
    }

    public AuthResponse login(LoginRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );
        } catch (BadCredentialsException e) {
            throw new UnauthorizedException("Usuario o contraseña incorrectos");
        }

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new UnauthorizedException("Usuario o contraseña incorrectos"));

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole().getRoleName());
        return new AuthResponse(token, user.getUsername(), user.getRole().getRoleName());
    }
}