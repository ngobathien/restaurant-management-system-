package com.restaurant.backend.auth.service;

import com.restaurant.backend.auth.dto.request.RegisterRequest;
import com.restaurant.backend.auth.dto.response.RegisterResponse;
import com.restaurant.backend.user.entity.Customer;
import com.restaurant.backend.user.entity.Role;
import com.restaurant.backend.user.entity.UserAccount;
import com.restaurant.backend.user.enums.RoleName;
import com.restaurant.backend.common.exception.BadRequestException;
import com.restaurant.backend.common.exception.ResourceNotFoundException;
import com.restaurant.backend.user.repository.CustomerRepository;
import com.restaurant.backend.user.repository.RoleRepository;
import com.restaurant.backend.user.repository.UserAccountRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserAccountRepository userAccountRepository;
    private final CustomerRepository customerRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;


    @Transactional
    public RegisterResponse register(RegisterRequest registerRequest) {
        // check email
        boolean emailExists = userAccountRepository.existsByEmail(registerRequest.getEmail());
        if (emailExists) {
            throw new BadRequestException("Email already exists");
        }

        // check username
        boolean usernameExists = userAccountRepository.existsByUsername(registerRequest.getUsername());
        if (usernameExists) {
            throw new BadRequestException("Username already exists");
        }

        Role customerRole = roleRepository.findByRoleName(RoleName.CUSTOMER)
                .orElseThrow(() -> new ResourceNotFoundException("Default role CUSTOMER not found"));


        // ========================= UserAccount =========================
        UserAccount userAccount = new UserAccount();

        // username
        userAccount.setUsername(registerRequest.getUsername());

        // email
        userAccount.setEmail(registerRequest.getEmail());

        // hash password using BCrypt
        String passwordHash = passwordEncoder.encode(
                registerRequest.getPassword()
        );
        userAccount.setPasswordHash(passwordHash);

        // phoneNumber
        userAccount.setPhoneNumber(registerRequest.getPhoneNumber());

        // role
        userAccount.setRole(customerRole);

        // save UserAccount data register in database
        UserAccount savedUserAccount = userAccountRepository.save(userAccount);

        // ========================= Customer =========================
        Customer customer = new Customer();

        // fullName
        customer.setFullName(registerRequest.getFullName());

        customer.setUserAccount(savedUserAccount);

        // save Customer data register in database
        Customer savedCustomer = customerRepository.save(customer);


//        create data response for client
        RegisterResponse registerResponse = new RegisterResponse(
                savedUserAccount.getUserAccountId(), // userAccountId
                savedUserAccount.getUsername(), // username
                savedUserAccount.getEmail(), // email
                savedCustomer.getFullName(), //fullName
                savedUserAccount.getPhoneNumber(), // phoneNumber
                savedUserAccount.getUserStatus() //userStatus
        );
        return registerResponse;
    }
}
