package com.example.RecipeApplication.service.impl;

import com.example.RecipeApplication.dto.RegistrationDto;
import com.example.RecipeApplication.model.Role;
import com.example.RecipeApplication.model.UserEntity;
import com.example.RecipeApplication.repository.RoleRepository;
import com.example.RecipeApplication.repository.UserRepository;
import com.example.RecipeApplication.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;
    private RoleRepository roleRepository;
    private PasswordEncoder passwordEncoder;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Saves a new user with a default role and encoded password
    @Override
    public void saveUser(RegistrationDto registrationDto) {
        UserEntity user = new UserEntity();
        user.setUsername(registrationDto.getUsername());
        user.setEmail(registrationDto.getEmail());
        user.setPassword(passwordEncoder.encode(registrationDto.getPassword()));
        Role role = roleRepository.findByName("USER");
        user.setRoles(Arrays.asList(role));
        userRepository.save(user);
    }

    // Finds a user by their email address
    @Override
    public UserEntity findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // Finds a user by their username
    @Override
    public UserEntity findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
