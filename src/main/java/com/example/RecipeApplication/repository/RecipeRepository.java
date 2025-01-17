package com.example.RecipeApplication.repository;

import com.example.RecipeApplication.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long> {


    @Query("""
    SELECT r 
    FROM Recipe r 
    WHERE LOWER(r.name) LIKE LOWER(CONCAT('%', :query, '%')) 
       OR LOWER(r.dishType) LIKE LOWER(CONCAT('%', :query, '%')) 
       OR LOWER(r.preparationTime) LIKE LOWER(CONCAT('%', :query, '%')) 
       OR LOWER(r.ingredients) LIKE LOWER(CONCAT('%', :query, '%'))
    """)
    List<Recipe> searchRecipes(String query);



}


