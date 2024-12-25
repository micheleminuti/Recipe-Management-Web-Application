package com.example.RecipeApplication.service.impl;

import com.example.RecipeApplication.dto.RecipeDto;
import com.example.RecipeApplication.model.Recipe;
import com.example.RecipeApplication.repository.RecipeRepository;
import com.example.RecipeApplication.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecipeServiceImpl implements RecipeService {

    private RecipeRepository recipeRepository;

    @Autowired
    public RecipeServiceImpl(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    @Override
    public List<RecipeDto> findAllRecipes() {
        List<Recipe> recipes = recipeRepository.findAll();
        return recipes.stream().map((recipe) -> mapToRecipeDto(recipe)).collect(Collectors.toList());
    }

    private RecipeDto mapToRecipeDto(Recipe recipe) {
        RecipeDto recipeDto = RecipeDto.builder()
                .id(recipe.getId())
                .name(recipe.getName())
                .dishType(recipe.getDishType())
                .ingredients(recipe.getIngredients())
                .preparationTime(recipe.getPreparationTime())
                .instructions(recipe.getInstructions())
                .build();
        return recipeDto;
    }

}
