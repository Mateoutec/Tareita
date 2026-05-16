package com.flyaway.service;

import com.flyaway.dto.NewIdDTO;
import com.flyaway.dto.RegisterUserDTO;
import com.flyaway.dto.UserResponseDTO;
import com.flyaway.exception.ApiException;
import com.flyaway.model.Customer;
import com.flyaway.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(CustomerRepository customerRepository, PasswordEncoder passwordEncoder) {
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public NewIdDTO register(RegisterUserDTO dto) {
        String email = dto.getEmail().trim().toLowerCase();
        if (customerRepository.existsByEmail(email)) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Email already registered");
        }
        Customer saved = customerRepository.save(new Customer(
                dto.getFirstName().trim(),
                dto.getLastName().trim(),
                email,
                passwordEncoder.encode(dto.getPassword())
        ));
        return new NewIdDTO(saved.getId());
    }

    public UserResponseDTO findById(Long id) {
        Customer user = getById(id);
        return UserResponseDTO.from(user);
    }

    public Customer getById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));
    }

    public Customer getByEmail(String email) {
        return customerRepository.findByEmail(email)
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Authenticated user not found"));
    }
}
