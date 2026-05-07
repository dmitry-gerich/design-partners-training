package com.workshop.recipe;

import java.util.List;

public class Recipe {

    private final Long id;
    private final String name;
    private final String description;
    private final List<String> ingredients;
    private final int prepTimeMinutes;

    public Recipe(Long id, String name, String description, List<String> ingredients, int prepTimeMinutes) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.ingredients = ingredients;
        this.prepTimeMinutes = prepTimeMinutes;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getIngredients() {
        return ingredients;
    }

    public int getPrepTimeMinutes() {
        return prepTimeMinutes;
    }
}
