package com.flyaway.service;

import com.flyaway.dto.AuthToken;
import com.flyaway.dto.LoginDTO;
import com.flyaway.exception.ApiException;
import com.flyaway.model.Customer;
import com.flyaway.repository.CustomerRepository;
import com.flyaway.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(CustomerRepository customerRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthToken login(LoginDTO dto) {
        String email = dto.getEmail().trim().toLowerCase();
        Customer user = customerRepository.findByEmail(email)
                .orElseThrow(() -> new ApiException(HttpStatus.BAD_REQUEST, "Unknown email"));
        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Wrong password");
        }
        return new AuthToken(jwtService.generateToken(user.getEmail()));
    }
}
