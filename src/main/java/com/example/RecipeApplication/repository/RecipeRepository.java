package com.example.RecipeApplication.repository;

import com.example.RecipeApplication.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long> {


    // Trova ricette per nome (case-insensitive)
    List<Recipe> findByNameIgnoreCase(String name);

/*
    // Trova ricette per tipo di piatto (dishType)
    List<Recipe> findByDishType(String dishType);

    // Trova ricette che contengono un certo ingrediente
    List<Recipe> findByIngredientsContainingIgnoreCase(String ingredient);

    // Trova ricette con tempo di preparazione massimo specificato
    List<Recipe> findByPreparationTimeLessThanEqual(int maxPreparationTime);

    // Trova ricette che contengono più ingredienti specifici
    @Query("SELECT r FROM Recipe r WHERE r.ingredients LIKE %:ingredient1% AND r.ingredients LIKE %:ingredient2%")
    List<Recipe> findByMultipleIngredients(@Param("ingredient1") String ingredient1, @Param("ingredient2") String ingredient2);
*/
}


