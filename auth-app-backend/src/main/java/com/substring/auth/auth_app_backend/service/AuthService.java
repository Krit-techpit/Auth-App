package com.substring.auth.auth_app_backend.service;

import com.substring.auth.auth_app_backend.dtos.UserDto;

public interface AuthService {
    UserDto registerUser(UserDto userDto);
}
