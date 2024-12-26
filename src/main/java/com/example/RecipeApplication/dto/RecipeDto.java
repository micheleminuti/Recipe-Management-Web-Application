package com.example.RecipeApplication.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder //ora funziona

public class RecipeDto {
    private Long id;
    private String name;
    private String photoUrl;
    private String dishType;      // "Appetizer", "Main Course", "Dessert"
    private String ingredients;   // "Pasta, Tomato, Basil"
    private int preparationTime;  // Time in minutes
    private String instructions;  // Recipe preparation instructions
}
