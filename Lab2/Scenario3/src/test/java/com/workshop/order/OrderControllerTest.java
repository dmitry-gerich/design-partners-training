package com.workshop.order;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    // --- Existing tests (pass) ---

    @Test
    void createOrder_validItems_returnsOrder() throws Exception {
        mockMvc.perform(post("/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("[{\"name\":\"Widget\",\"quantity\":2,\"unitPrice\":10.00}]"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.total").value(20.00))
                .andExpect(jsonPath("$.status").value("PENDING"));
    }

    @Test
    void createOrder_emptyItems_returnsBadRequest() throws Exception {
        mockMvc.perform(post("/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("[]"))
                .andExpect(status().isBadRequest());
    }

    // --- Promo code endpoint tests (FAIL) ---

    @Test
    void createOrder_withPromoCode_appliesDiscount() throws Exception {
        mockMvc.perform(post("/orders")
                        .param("promoCode", "SAVE20")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("[{\"name\":\"Widget\",\"quantity\":2,\"unitPrice\":50.00}]"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.promoCode").value("SAVE20"))
                .andExpect(jsonPath("$.total").value(80.00));  // 20% off 100.00
    }

    @Test
    void createOrder_withInvalidPromoCode_returnsBadRequest() throws Exception {
        mockMvc.perform(post("/orders")
                        .param("promoCode", "FAKECODE")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("[{\"name\":\"Widget\",\"quantity\":1,\"unitPrice\":50.00}]"))
                .andExpect(status().isBadRequest());
    }
}
