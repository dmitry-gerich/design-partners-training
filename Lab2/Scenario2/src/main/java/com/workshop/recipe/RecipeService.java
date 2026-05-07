package com.workshop.recipe;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecipeService {

    private final RecipeDataStore dataStore;

    public RecipeService(RecipeDataStore dataStore) {
        this.dataStore = dataStore;
    }

    public List<Recipe> findAll() {
        return dataStore.getAllRecipes();
    }

    public Optional<Recipe> findById(Long id) {
        return dataStore.getAllRecipes().stream()
                .filter(recipe -> recipe.getId().equals(id))
                .findFirst();
    }

    public SearchResult<Recipe> searchByName(String name) {
        if (name == null || name.isBlank()) {
            return new SearchResult<>(findAll());
        }
        List<Recipe> results = dataStore.getAllRecipes().stream()
                .filter(recipe -> recipe.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
        return new SearchResult<>(results);
    }

    public SearchResult<Recipe> searchByIngredient(String ingredient) {
        // TODO: implement ingredient search
        return new SearchResult<>(List.of());
    }
}
