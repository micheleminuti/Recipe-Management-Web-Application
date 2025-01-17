package com.example.RecipeApplication.service.impl;

import com.example.RecipeApplication.dto.RecipeDto;
import com.example.RecipeApplication.model.Recipe;
import com.example.RecipeApplication.model.UserEntity;
import com.example.RecipeApplication.repository.RecipeRepository;
import com.example.RecipeApplication.repository.UserRepository;
import com.example.RecipeApplication.security.SecurityUtil;
import com.example.RecipeApplication.service.RecipeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class RecipeServiceImpl implements RecipeService {

    private RecipeRepository recipeRepository;
    private UserRepository userRepository;

    @Autowired
    public RecipeServiceImpl(RecipeRepository recipeRepository, UserRepository userRepository) {
        this.userRepository = userRepository;
        this.recipeRepository = recipeRepository;
    }

    // Retrieves all recipes and maps them to RecipeDto
    @Override
    public List<RecipeDto> findAllRecipes() {
        List<Recipe> recipes = recipeRepository.findAll();
        return recipes.stream().map((recipe) -> mapToRecipeDto(recipe)).collect(Collectors.toList());
    }

    // Saves a new recipe and associates it with the current user
    @Override
    public Recipe saveRecipe(RecipeDto recipeDto) {
        String username = SecurityUtil.getSessionUser();
        UserEntity user = userRepository.findByUsername(username);
        Recipe recipe = mapToRecipe(recipeDto);
        recipe.setCreatedBy(user);
        return recipeRepository.save(recipe);
    }

    // Finds a recipe by its ID and maps it to RecipeDto
    @Override
    public RecipeDto findRecipeById(long recipeId) {
        Recipe recipe = recipeRepository.findById(recipeId).get();
        return mapToRecipeDto(recipe);
    }

    // Updates an existing recipe and associates it with the current user
    @Override
    public void updateRecipe(RecipeDto recipeDto) {
        String username = SecurityUtil.getSessionUser();
        UserEntity user = userRepository.findByUsername(username);
        Recipe recipe = mapToRecipe(recipeDto);
        recipe.setCreatedBy(user);
        recipeRepository.save(recipe);
    }

    // Deletes a recipe by its ID
    @Override
    public void delete(long recipeId) {
        recipeRepository.deleteById(recipeId);
    }

    // Searches recipes based on the query string and returns them as RecipeDto
    @Override
    public List<RecipeDto> searchRecipes(String query) {
        List<Recipe> recipes = recipeRepository.searchRecipes(query);
        return recipes.stream().map((recipe) -> mapToRecipeDto(recipe)).collect(Collectors.toList());
    }

    // Maps RecipeDto to Recipe entity
    private Recipe mapToRecipe(RecipeDto recipe) {
        Recipe recipeDto = Recipe.builder()
                .id(recipe.getId())
                .name(recipe.getName())
                .photoUrl(recipe.getPhotoUrl())
                .dishType(recipe.getDishType())
                .ingredients(recipe.getIngredients())
                .preparationTime(recipe.getPreparationTime())
                .instructions(recipe.getInstructions())
                .createdBy(recipe.getCreatedBy())
                .build();
        return recipeDto;
    }

    // Maps Recipe entity to RecipeDto
    private RecipeDto mapToRecipeDto(Recipe recipe) {
        RecipeDto recipeDto = RecipeDto.builder()
                .id(recipe.getId())
                .name(recipe.getName())
                .photoUrl(recipe.getPhotoUrl())
                .dishType(recipe.getDishType())
                .ingredients(recipe.getIngredients())
                .preparationTime(recipe.getPreparationTime())
                .instructions(recipe.getInstructions())
                .createdBy(recipe.getCreatedBy())
                .build();
        return recipeDto;
    }
}
