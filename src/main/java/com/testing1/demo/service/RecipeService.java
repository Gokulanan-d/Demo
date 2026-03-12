package com.testing1.demo.service;

import com.testing1.demo.entity.Recipe;
import com.testing1.demo.repository.RecipeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeService {
    @Autowired
    private RecipeRepo recipeRepo;

    public Page<Recipe> getAllRecipes(int page, int size) {
        return recipeRepo.findAll(PageRequest.of(page, size));
    }
    public List<Recipe> getTopRatedRecipes(int limit) {
        // We create a "page" of size 'limit', starting at page 0
        return recipeRepo.findAllByOrderByRatingDesc(PageRequest.of(0, limit));
    }

    public Recipe addRecipe(Recipe recipe) {
        if (recipe.getPrepTime() != null && recipe.getCookTime() != null) {
            recipe.setTotalTime(recipe.getPrepTime() + recipe.getCookTime());
        }
        return recipeRepo.save(recipe);
    }
}
