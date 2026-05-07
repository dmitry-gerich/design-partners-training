package com.workshop.recipe;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RecipeDataStore {

    private final List<Recipe> recipes = List.of(
            new Recipe(1L, "Spaghetti Carbonara", "Classic Italian pasta with eggs and pancetta",
                    List.of("spaghetti", "eggs", "pancetta", "parmesan", "black pepper"), 25),
            new Recipe(2L, "Chicken Stir Fry", "Quick and easy weeknight dinner",
                    List.of("chicken breast", "soy sauce", "garlic", "ginger", "bell pepper", "broccoli"), 20),
            new Recipe(3L, "Caesar Salad", "Crisp romaine with classic dressing",
                    List.of("romaine lettuce", "parmesan", "croutons", "garlic", "lemon juice", "olive oil"), 15),
            new Recipe(4L, "Tomato Basil Soup", "Creamy comfort soup",
                    List.of("tomatoes", "basil", "garlic", "onion", "cream", "olive oil"), 30),
            new Recipe(5L, "Garlic Bread", "Perfect side dish",
                    List.of("baguette", "butter", "garlic", "parsley"), 10),
            new Recipe(6L, "Greek Salad", "Fresh Mediterranean salad",
                    List.of("cucumber", "tomatoes", "red onion", "feta cheese", "olives", "olive oil"), 10),
            new Recipe(7L, "Mushroom Risotto", "Creamy Italian rice dish",
                    List.of("arborio rice", "mushrooms", "onion", "garlic", "parmesan", "white wine", "butter"), 40),
            new Recipe(8L, "Fish Tacos", "Light and zesty tacos",
                    List.of("white fish", "tortillas", "cabbage", "lime", "sour cream", "garlic"), 20),
            new Recipe(9L, "Pasta Aglio e Olio", "Simple garlic and oil pasta",
                    List.of("spaghetti", "garlic", "olive oil", "red pepper flakes", "parsley"), 15),
            new Recipe(10L, "Caprese Salad", "Simple Italian tomato and mozzarella salad",
                    List.of("tomatoes", "mozzarella", "basil", "olive oil", "balsamic vinegar"), 5)
    );

    public List<Recipe> getAllRecipes() {
        return recipes;
    }
}
