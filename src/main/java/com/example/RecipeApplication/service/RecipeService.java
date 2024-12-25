package com.example.RecipeApplication.service;

import com.example.RecipeApplication.dto.RecipeDto;

import java.util.List;

public interface RecipeService{
    List<RecipeDto> findAllRecipes();
}