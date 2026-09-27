package com.distance.distancecalculator.service;

import com.distance.distancecalculator.dto.AuthResponse;
import com.distance.distancecalculator.dto.LoginRequest;
import com.distance.distancecalculator.dto.SignUpRequest;
import com.distance.distancecalculator.entity.User;
import com.distance.distancecalculator.exception.EmailAlreadyExistsException;
import com.distance.distancecalculator.repository.UserRepository;
import com.distance.distancecalculator.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;

    /**
     * Registers a new user and returns a JWT so the app can log in immediately.
     *
     * @throws EmailAlreadyExistsException if the email is already registered
     */
    @Transactional
    public AuthResponse signUp(SignUpRequest request) {
        String email = normalizeEmail(request.getEmail());

        if (userRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException(email);
        }

        User user = User.builder()
                .name(request.getName().trim())
                .email(email)
                .password(passwordEncoder.encode(request.getPassword()))
                .build();
        user = userRepository.saveAndFlush(user);

        log.info("New user registered: id={}", user.getId());
        return buildAuthResponse(user);
    }

    /**
     * Verifies credentials and returns a fresh JWT.
     *
     * @throws BadCredentialsException if the email/password combination is wrong
     */
    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        String email = normalizeEmail(request.getEmail());

        // Checks the BCrypt hash; throws BadCredentialsException for unknown email or wrong password
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, request.getPassword()));

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new BadCredentialsException("Invalid email or password"));

        return buildAuthResponse(user);
    }

    private AuthResponse buildAuthResponse(User user) {
        String token = tokenProvider.generateToken(user.getId(), user.getEmail());
        return AuthResponse.builder()
                .token(token)
                .expiresIn(tokenProvider.getExpirationMs())
                .userId(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }

    /** Emails are case-insensitive: "John@Mail.com" and "john@mail.com" are the same account. */
    private String normalizeEmail(String email) {
        return email.trim().toLowerCase();
    }
}
