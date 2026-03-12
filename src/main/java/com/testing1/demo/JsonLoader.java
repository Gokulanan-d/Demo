package com.testing1.demo;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.testing1.demo.dto.RecipeDto;
import com.testing1.demo.entity.Recipe;
import com.testing1.demo.repository.RecipeRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.io.InputStream;
import java.util.*;

@Component
public class JsonLoader implements CommandLineRunner {

    private final RecipeRepo recipeRepo;
    private final ObjectMapper mapper = new ObjectMapper();

    public JsonLoader(RecipeRepo recipeRepo) {
        this.recipeRepo = recipeRepo;
    }

    @Override
    public void run(String... args) throws Exception {
        if (recipeRepo.count() > 0) {
            System.out.println("Data already loaded. Skipping JSON import.");
            return;
        }

        InputStream input = getClass().getResourceAsStream("/recipes_sample.json");

        // ✅ Root is {"0":{...}, "1":{...}, ...} — must read as Map, NOT List
        Map<String, RecipeDto> dtoMap = mapper.readValue(
                input, new TypeReference<Map<String, RecipeDto>>() {}
        );

        List<Recipe> recipes = new ArrayList<>();

        for (RecipeDto dto : dtoMap.values()) {
            Recipe recipe = new Recipe();

            recipe.setTitle(dto.getTitle());
            recipe.setCuisine(dto.getCuisine());
            recipe.setRating(cleanDouble(dto.getRating()));
            recipe.setPrepTime(cleanInteger(dto.getPrepTime()));
            recipe.setCookTime(cleanInteger(dto.getCookTime()));
            recipe.setTotalTime(cleanInteger(dto.getTotalTime()));
            recipe.setDescription(dto.getDescription());
            recipe.setNutrients(dto.getNutrients());
            recipe.setServes(dto.getServes());

            recipes.add(recipe);
        }

        recipeRepo.saveAll(recipes);
        System.out.println("Recipes loaded: " + recipes.size());
    }

    private Double cleanDouble(String value) {
        if (value == null || value.equalsIgnoreCase("NaN")) return null;
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private Integer cleanInteger(String value) {
        if (value == null || value.equalsIgnoreCase("NaN")) return null;
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}