package com.testing1.demo.controller;
import com.testing1.demo.entity.Recipe;
import com.testing1.demo.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/recipes")
public class RecipeController {

    @Autowired
    private RecipeService recipeService;

    @GetMapping
    public Page<Recipe> getRecipes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return recipeService.getAllRecipes(page, size);
    }
    @GetMapping("/top")
    public Map<String, Object> getTopRecipes(@RequestParam(defaultValue = "5") int limit) {
        List<Recipe> topRecipes = recipeService.getTopRatedRecipes(limit);

        // We wrap it in a "data" key to match your requirement exactly
        Map<String, Object> response = new HashMap<>();
        response.put("data", topRecipes);

        return response;
    }


    @PostMapping
    public ResponseEntity<Recipe> addRecipe(@RequestBody Recipe recipe) {
        return ResponseEntity.status(HttpStatus.CREATED).body(recipeService.addRecipe(recipe));
    }
}