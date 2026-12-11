package com.shukla.service.impl;

import com.shukla.enums.UserRole;
import com.shukla.model.Users;
import com.shukla.payload.dto.UserDto;
import com.shukla.payload.response.AuthResponse;
import com.shukla.repsitory.UserRepository;
import com.shukla.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;

    @Override
    public AuthResponse signup(UserDto req) {
        Users existingUser = userRepository.findByEmail(req.getEmail());
        if(existingUser!=null){
            throw new RuntimeException("email already registered!");
        }
        if(req.getRole()== UserRole.ROLE_SYSTEM_ADMIN){
            throw new RuntimeException("You cannot sign up system admins!");
        }
        Users newUser = Users.builder()
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .phone(req.getPhone())
                .role(req.getRole())
                .fullName(req.getFullName())
                .lastLogin(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        Users savedUser = userRepository.save(newUser);
        return null;
    }

    @Override
    public AuthResponse login(String email, String password) {
        return null;
    }
}
