package com.example.RecipeApplication.controller;

import com.example.RecipeApplication.dto.RecipeDto;
import com.example.RecipeApplication.model.Recipe;
import com.example.RecipeApplication.model.UserEntity;
import com.example.RecipeApplication.security.SecurityUtil;
import com.example.RecipeApplication.service.RecipeService;
import com.example.RecipeApplication.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class RecipeController {

    private RecipeService recipeService;
    private UserService userService;

    @Autowired
    public RecipeController(RecipeService recipeService, UserService userService) {
        this.userService = userService;
        this.recipeService = recipeService;
    }

    // Handles the request to list all recipes
    @GetMapping("/recipes")
    public String listRecipes(Model model){
        UserEntity user = new UserEntity();
        List<RecipeDto> recipes = recipeService.findAllRecipes();
        String username = SecurityUtil.getSessionUser();
        if (username != null) {
            user = userService.findByUsername(username);
            model.addAttribute("user", user);
        }
        model.addAttribute("user", user);
        model.addAttribute("recipes", recipes);
        return "recipes-list";
    }

    // Handles the request to view details of a specific recipe
    @GetMapping("/recipes/{recipeId}")
    public String recipeDetail(@PathVariable ("recipeId") long recipeId, Model model){
        UserEntity user = new UserEntity();
        RecipeDto recipeDto = recipeService.findRecipeById(recipeId);
        String username = SecurityUtil.getSessionUser();
        if (username != null) {
            user = userService.findByUsername(username);
            model.addAttribute("user", user);
        }
        model.addAttribute("user", user);
        model.addAttribute("recipe", recipeDto);
        return "recipe-detail";
    }

    // Returns the form to create a new recipe
    @GetMapping("/recipes/new")
    public String createRecipeForm(Model model){
        Recipe recipe = new Recipe();
        model.addAttribute("recipe", recipe);
        return "recipes-create";
    }

    // Handles the request to delete a recipe
    @GetMapping("/recipes/{recipeId}/delete")
    public String deleteRecipe(@PathVariable ("recipeId") long recipeId){
        recipeService.delete(recipeId);
        return "redirect:/recipes";
    }

    // Handles the request to search recipes based on a query
    @GetMapping("/recipes/search")
    public String searchRecipe(@RequestParam(value = "query") String query, Model model){
        List<RecipeDto> recipes = recipeService.searchRecipes(query);
        model.addAttribute("recipes", recipes);
        return "recipes-list";
    }

    // Handles the request to save a new recipe
    @PostMapping("/recipes/new")
    public String saveRecipe(@Valid @ModelAttribute("recipe") RecipeDto recipeDto, BindingResult result, Model model){
        if(result.hasErrors()){
            model.addAttribute("recipe", recipeDto);
            return "recipes-create";
        }
        recipeService.saveRecipe(recipeDto);
        return "redirect:/recipes";
    }

    // Returns the form to edit an existing recipe
    @GetMapping("/recipes/{recipeId}/edit")
    public String editRecipeForm(@PathVariable("recipeId") Long recipeId, Model model){
        RecipeDto recipe = recipeService.findRecipeById(recipeId);
        model.addAttribute("recipe", recipe);
        return "recipes-edit";
    }

    // Handles the request to update an existing recipe
    @PostMapping("/recipes/{recipeId}/edit")
    public String updateRecipe(@PathVariable("recipeId") Long recipeId,
                               @Valid @ModelAttribute("recipe") RecipeDto recipe,
                               BindingResult result){
        if(result.hasErrors()){
            return "recipes-edit";
        }
        recipe.setId(recipeId);
        recipeService.updateRecipe(recipe);
        return "redirect:/recipes";
    }
}
