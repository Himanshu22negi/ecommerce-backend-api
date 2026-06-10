package com.himanshu.ecommerce_backend.service;

import com.himanshu.ecommerce_backend.dto.AuthResponse;
import com.himanshu.ecommerce_backend.dto.LoginRequest;
import com.himanshu.ecommerce_backend.dto.RegisterRequest;
import com.himanshu.ecommerce_backend.entity.User;
import com.himanshu.ecommerce_backend.enums.Role;
import com.himanshu.ecommerce_backend.repository.UserRepository;
import com.himanshu.ecommerce_backend.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthResponse register(RegisterRequest request) {
        // 1. Create a new User entity (Notice we are creating it manually, not injecting it!)
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        
        // 2. Hash the password before saving!
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        
        // 3. Assign a default role
        user.setRole(Role.CUSTOMER);

        // 4. Save to database
        userRepository.save(user);

        // 5. Generate and return the JWT token
        String jwtToken = jwtService.generateToken(user);
        return new AuthResponse(jwtToken);
    }

    public AuthResponse login(LoginRequest request) {
        // 1. Authenticate the user (This will throw an error if password/email is wrong)
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        // 2. If we reach here, credentials are correct. Fetch the user.
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found with email: " + request.getEmail()));

        // 3. Generate and return the JWT token
        String jwtToken = jwtService.generateToken(user);
        return new AuthResponse(jwtToken);
    }
}