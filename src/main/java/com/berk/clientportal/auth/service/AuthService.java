package com.berk.clientportal.auth.service;

import com.berk.clientportal.auth.dto.AuthResponse;
import com.berk.clientportal.auth.entity.User;
import com.berk.clientportal.auth.exception.EmailAlreadyExistsException;
import com.berk.clientportal.auth.exception.InvalidCredentialsException;
import com.berk.clientportal.auth.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthResponse register(String email, String rawPassword) {

        if(userRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException("Email already in use");
        }

        String hashedPassword = passwordEncoder.encode(rawPassword);

        User user = new User(email, hashedPassword);

        userRepository.save(user);

        return new AuthResponse(user.getEmail());
    }

    public AuthResponse login(String email, String rawPassword) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new InvalidCredentialsException("Invalid credentials"));

        boolean matches = passwordEncoder.matches(rawPassword, user.getPassword());

        if(!matches) {
            throw new InvalidCredentialsException("Invalid credentials");
        }

        return new AuthResponse(user.getEmail());
    }
}
