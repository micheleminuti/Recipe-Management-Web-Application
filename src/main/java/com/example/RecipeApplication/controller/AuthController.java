package com.example.RecipeApplication.controller;

import com.example.RecipeApplication.dto.RegistrationDto;
import com.example.RecipeApplication.model.UserEntity;
import com.example.RecipeApplication.service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // Displays the login page
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // Displays the registration form
    @GetMapping("/register")
    public String getRegisterForm(Model model) {
        RegistrationDto user = new RegistrationDto();
        model.addAttribute("user", user);
        return "register";
    }

    // Handles the registration form submission
    @PostMapping("/register/save")
    public String register(@Valid  @ModelAttribute("user") RegistrationDto user,
                           BindingResult result, Model model) {
        // Checks if the email or username is already taken
        UserEntity existingUsersEmail = userService.findByEmail(user.getEmail());
        if (existingUsersEmail != null && existingUsersEmail.getEmail() != null && !existingUsersEmail.getEmail().isEmpty()) {
            return "redirect:/register?fail";
        }
        UserEntity existingUserUsername = userService.findByUsername(user.getUsername());
        if (existingUserUsername != null && existingUserUsername.getUsername() != null && !existingUserUsername.getUsername().isEmpty()) {
            return "redirect:/register?fail";
        }

        // If there are validation errors, returns to the registration form
        if (result.hasErrors()) {
            model.addAttribute("user", user);
            return "register";
        }

        // Saves the new user and redirects to the login page with a success message
        userService.saveUser(user);
        return "redirect:/login?success";
    }
}
