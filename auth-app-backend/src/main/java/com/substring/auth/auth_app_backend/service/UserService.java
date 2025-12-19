package com.substring.auth.auth_app_backend.service;

import com.substring.auth.auth_app_backend.dtos.UserDto;
import com.substring.auth.auth_app_backend.entities.User;

public interface UserService {
    //Create User
    UserDto createUser(UserDto userDto);
    //Get User by Email
    UserDto getUserByEmail(String email);
    //Update User
    UserDto updateUser(UserDto userDto, String userId);

    //Delete User
    void deleteUser(String userId);

    //Get user by Id
    UserDto getUserById(String userId);

    //Get All Users
    Iterable<UserDto> getAllUsers();


}
