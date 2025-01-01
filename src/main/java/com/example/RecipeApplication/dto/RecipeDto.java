package com.example.RecipeApplication.dto;

import com.example.RecipeApplication.model.UserEntity;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Data
@Builder //ora funziona

public class RecipeDto {
    private Long id;
    @NotEmpty(message = "Name should not be empty")
    private String name;
    @NotEmpty(message = "Photo URL should not be empty")
    private String photoUrl;
    @NotEmpty(message = "Dish type should not be empty")
    private String dishType;
    @NotEmpty(message = "Ingredients should not be empty")
    private String ingredients;
    @NotEmpty(message = "Preparation time should not be empty")
    private String preparationTime;
    @NotEmpty(message = "Instruction should not be empty")
    private String instructions;
    private UserEntity createdBy;
}
