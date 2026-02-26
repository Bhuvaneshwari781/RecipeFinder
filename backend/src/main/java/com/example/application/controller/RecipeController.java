package com.example.application.controller;
import com.example.application.entity.Recipe;
import com.example.application.repository.RecipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/recipes")
public class RecipeController {

    @Autowired
    private RecipeRepository recipeRepository;

    @GetMapping
    public ResponseEntity<List<Recipe>> getAllRecipes(@RequestParam(defaultValue = "10") int limit) {
        List<Recipe> recipes = recipeRepository.findAll();
        if (recipes.size() > limit) {
            recipes = recipes.subList(0, limit);
        }
        return ResponseEntity.ok(recipes);
    }   

    @PostMapping
    public ResponseEntity<Recipe> addRecipe(@RequestBody Recipe recipe) {
        Recipe savedRecipe = recipeRepository.save(recipe);
        return ResponseEntity.ok(savedRecipe);
    }
    
    @GetMapping("/top")
    public ResponseEntity<List<Recipe>> getTopRecipes(@RequestParam(defaultValue = "5") int limit) {
        
        List<Recipe> recipes = recipeRepository.findAll();
        recipes.sort((r1, r2) -> Float.compare(r2.getRating() != null ? r2.getRating() : 0, r1.getRating() != null ? r1.getRating() : 0));

        if (recipes.size() > limit) {
            recipes = recipes.subList(0, limit);
        }

        return ResponseEntity.ok(recipes);
    }
}