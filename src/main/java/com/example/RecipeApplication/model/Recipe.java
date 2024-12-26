package com.example.RecipeApplication.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "recipes")


public class Recipe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String photoUrl;
    private String dishType;      // "Appetizer", "Main Course", "Dessert"
    private String ingredients;   // "Pasta, Tomato, Basil"
    private int preparationTime;  // Time in minutes
    private String instructions;  // Recipe preparation instructions
}

