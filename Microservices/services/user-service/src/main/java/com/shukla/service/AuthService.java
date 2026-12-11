package com.shukla.service;

import com.shukla.payload.dto.UserDto;
import com.shukla.payload.response.AuthResponse;

public interface AuthService {

    AuthResponse signup(UserDto req);
    AuthResponse login(String email, String password);
}
