package com.example.application.service;

import com.example.application.entity.Recipe;
import com.example.application.repository.RecipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecipeService {

    @Autowired
    private RecipeRepository recipeRepository;

    public List<Recipe> getAllRecipes(int limit) {
    return recipeRepository.findAll()
            .stream()
            .limit(limit)   
            .collect(Collectors.toList());
    }

    public Recipe addRecipe(Recipe recipe) {
        return recipeRepository.save(recipe);
    }

    public List<Recipe> getTopRatedRecipes(int limit) {
        return recipeRepository.findAll()
                .stream()
                .sorted((r1, r2) -> Float.compare(r2.getRating() != null ? r2.getRating() : 0,                                                 r1.getRating() != null ? r1.getRating() : 0))
                .limit(limit)
                .collect(Collectors.toList());
    }
}