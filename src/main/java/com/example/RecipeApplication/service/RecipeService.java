package com.example.RecipeApplication.service;

import com.example.RecipeApplication.dto.RecipeDto;
import com.example.RecipeApplication.model.Recipe;

import java.util.List;

public interface RecipeService{

    List<RecipeDto> findAllRecipes();

    Recipe saveRecipe(RecipeDto recipeDto);

    RecipeDto findRecipeById(long recipeId);

    void updateRecipe(RecipeDto recipe);

    void delete(long recipeId);

    List<RecipeDto> searchRecipes(String query);

}