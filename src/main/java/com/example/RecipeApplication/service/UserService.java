package com.example.RecipeApplication.service;

import com.example.RecipeApplication.dto.RegistrationDto;
import com.example.RecipeApplication.model.UserEntity;
import jakarta.validation.constraints.NotEmpty;

public interface UserService {
    void saveUser(RegistrationDto registrationDto);

    UserEntity findByEmail(@NotEmpty String email);

    UserEntity findByUsername(@NotEmpty String username);

}
