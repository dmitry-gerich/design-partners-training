package com.workshop.recipe;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class RecipeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    // --- Existing tests (pass) ---

    @Test
    void listAll_returnsAllRecipes() throws Exception {
        mockMvc.perform(get("/recipes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(10));
    }

    @Test
    void getById_existingId_returnsRecipe() throws Exception {
        mockMvc.perform(get("/recipes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Spaghetti Carbonara"));
    }

    // --- New ingredient search endpoint tests (FAIL — endpoint not implemented) ---

    @Test
    void searchByIngredient_returnsSearchResult() throws Exception {
        mockMvc.perform(get("/recipes/search").param("ingredient", "garlic"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(7))
                .andExpect(jsonPath("$.items").isArray());
    }

    @Test
    void searchByIngredient_noMatch_returnsEmptyResult() throws Exception {
        mockMvc.perform(get("/recipes/search").param("ingredient", "truffle"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(0))
                .andExpect(jsonPath("$.items").isEmpty());
    }
}
