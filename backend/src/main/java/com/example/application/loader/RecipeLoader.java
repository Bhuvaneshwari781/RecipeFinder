package com.example.application.loader;

import com.example.application.entity.Recipe;
import com.example.application.repository.RecipeRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.InputStream;

@Component
public class RecipeLoader implements CommandLineRunner {

    private final RecipeRepository repository;

    public RecipeLoader(RecipeRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        
        InputStream is = getClass().getResourceAsStream("/recipes.json");
        JsonNode root = mapper.readTree(is);

        for (JsonNode node : root) {
            Recipe recipe = new Recipe();
            recipe.setTitle(node.get("title").asText());
            recipe.setCuisine(node.get("cuisine").asText());
            recipe.setRating(node.has("rating") ? (float) node.get("rating").asDouble() : null);
            recipe.setPrepTime(node.get("prep_time").asInt());
            recipe.setCookTime(node.get("cook_time").asInt());
            recipe.setTotalTime(recipe.getPrepTime() + recipe.getCookTime());
            recipe.setDescription(node.get("description").asText());
            recipe.setServes(node.get("serves").asText());

           
            recipe.setNutrients(node.get("nutrients").toString());
            recipe.setIngredients(node.get("ingredients").toString());
            recipe.setInstructions(node.get("instructions").toString());

            repository.save(recipe);
        }

        System.out.println("All recipes loaded successfully!");
    }
}