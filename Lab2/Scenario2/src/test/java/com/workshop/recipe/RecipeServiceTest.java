package com.workshop.recipe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

class RecipeServiceTest {

    private RecipeService recipeService;

    @BeforeEach
    void setUp() {
        recipeService = new RecipeService(new RecipeDataStore());
    }

    // --- Existing tests (pass) ---

    @Test
    void findAll_returnsAllRecipes() {
        List<Recipe> results = recipeService.findAll();

        assertThat(results).hasSize(10);
    }

    @Test
    void findById_existingId_returnsRecipe() {
        Optional<Recipe> result = recipeService.findById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Spaghetti Carbonara");
    }

    @Test
    void searchByName_returnsMatchingRecipes() {
        SearchResult<Recipe> result = recipeService.searchByName("salad");

        assertThat(result.getCount()).isEqualTo(3);
        assertThat(result.getItems()).extracting(Recipe::getName)
                .containsExactlyInAnyOrder("Caesar Salad", "Greek Salad", "Caprese Salad");
    }

    @Test
    void searchByName_emptyParam_returnsAll() {
        SearchResult<Recipe> result = recipeService.searchByName("");

        assertThat(result.getCount()).isEqualTo(10);
    }

    // --- New ingredient search tests (FAIL — method not implemented) ---

    @Test
    void searchByIngredient_returnsMatchingRecipes() {
        SearchResult<Recipe> result = recipeService.searchByIngredient("garlic");

        assertThat(result.getCount()).isEqualTo(7);
        assertThat(result.getItems()).extracting(Recipe::getName)
                .contains("Chicken Stir Fry", "Caesar Salad", "Garlic Bread");
    }

    @Test
    void searchByIngredient_caseInsensitive_returnsMatchingRecipes() {
        SearchResult<Recipe> result = recipeService.searchByIngredient("GARLIC");

        assertThat(result.getCount()).isEqualTo(7);
    }

    @Test
    void searchByIngredient_partialMatch_returnsMatchingRecipes() {
        SearchResult<Recipe> result = recipeService.searchByIngredient("olive");

        assertThat(result.getCount()).isEqualTo(5);
        assertThat(result.getItems()).extracting(Recipe::getName)
                .contains("Caesar Salad", "Tomato Basil Soup", "Greek Salad");
    }

    @Test
    void searchByIngredient_emptyParam_returnsAll() {
        SearchResult<Recipe> result = recipeService.searchByIngredient("");

        assertThat(result.getCount()).isEqualTo(10);
    }
}
