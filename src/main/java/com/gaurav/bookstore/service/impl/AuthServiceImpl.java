package com.gaurav.bookstore.service.impl;

import com.gaurav.bookstore.config.AppProperties;
import com.gaurav.bookstore.dto.auth.AuthResponse;
import com.gaurav.bookstore.dto.auth.LoginRequest;
import com.gaurav.bookstore.dto.auth.RegisterRequest;
import com.gaurav.bookstore.entity.Role;
import com.gaurav.bookstore.entity.RoleName;
import com.gaurav.bookstore.entity.User;
import com.gaurav.bookstore.exception.DuplicateResourceException;
import com.gaurav.bookstore.exception.ResourceNotFoundException;
import com.gaurav.bookstore.repository.RoleRepository;
import com.gaurav.bookstore.repository.UserRepository;
import com.gaurav.bookstore.security.JwtService;
import com.gaurav.bookstore.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final AppProperties appProperties;

    @Override
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmailIgnoreCase(request.email())) {
            throw new DuplicateResourceException("User already exists with email: " + request.email());
        }

        var user = new User();
        user.setFullName(request.fullName());
        user.setEmail(request.email().toLowerCase());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(resolveRole(RoleName.USER));
        userRepository.save(user);

        var token = jwtService.generateToken(org.springframework.security.core.userdetails.User.builder()
                .username(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRole().getName().name())
                .build());

        return new AuthResponse(
                token,
                "Bearer",
                appProperties.getJwt().getExpirationMillis(),
                user.getEmail(),
                user.getRole().getName().name()
        );
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );

        var user = userRepository.findByEmailIgnoreCase(request.email())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        var token = jwtService.generateToken(org.springframework.security.core.userdetails.User.builder()
                .username(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRole().getName().name())
                .build());

        return new AuthResponse(
                token,
                "Bearer",
                appProperties.getJwt().getExpirationMillis(),
                user.getEmail(),
                user.getRole().getName().name()
        );
    }

    private Role resolveRole(RoleName roleName) {
        return roleRepository.findByName(roleName)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found: " + roleName));
    }
}
