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

    @Override
    public List<RecipeDto> findAllRecipes() {
        List<Recipe> recipes = recipeRepository.findAll();
        return recipes.stream().map((recipe) -> mapToRecipeDto(recipe)).collect(Collectors.toList());
    }

    @Override
    public Recipe saveRecipe(RecipeDto recipeDto) {
        String username = SecurityUtil.getSessionUser();
        UserEntity user = userRepository.findByUsername(username);
        Recipe recipe = mapToRecipe(recipeDto);
        recipe.setCreatedBy(user);
        return recipeRepository.save(recipe);
    }

    @Override
    public RecipeDto findRecipeById(long recipeId) {
        Recipe recipe = recipeRepository.findById(recipeId).get();
        return mapToRecipeDto(recipe);
    }

    @Override
    public void updateRecipe(RecipeDto recipeDto) {
        String username = SecurityUtil.getSessionUser();
        UserEntity user = userRepository.findByUsername(username);
        Recipe recipe = mapToRecipe(recipeDto);
        recipe.setCreatedBy(user);
        recipeRepository.save(recipe);
    }

    @Override
    public void delete(long recipeId) {
        recipeRepository.deleteById(recipeId);
    }

    @Override
    public List<RecipeDto> searchRecipes(String query) {
        List<Recipe> recipes = recipeRepository.searchRecipes(query);
        return recipes.stream().map((recipe) -> mapToRecipeDto(recipe)).collect(Collectors.toList());
    }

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
