package com.workshop.supporttickets.controller;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TicketControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Nested
    class ExistingBehavior {

        @Test
        void noParamsReturnsAllTickets() throws Exception {
            mockMvc.perform(get("/api/tickets"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$", hasSize(8)));
        }

        @Test
        void queryFilters() throws Exception {
            mockMvc.perform(get("/api/tickets").param("query", "safari"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$", hasSize(1)))
                    .andExpect(jsonPath("$[0].id").value("TK-001"));
        }

        @Test
        void statusFilters() throws Exception {
            mockMvc.perform(get("/api/tickets").param("status", "resolved"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$", hasSize(2)));
        }

        @Test
        void sortByCreatedAtAscending() throws Exception {
            mockMvc.perform(get("/api/tickets")
                            .param("sortBy", "createdAt")
                            .param("direction", "asc"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$[0].id").value("TK-005"))
                    .andExpect(jsonPath("$[7].id").value("TK-008"));
        }

        @Test
        void sortByTitleDescending() throws Exception {
            mockMvc.perform(get("/api/tickets")
                            .param("sortBy", "title")
                            .param("direction", "desc"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$[0].title").value("Update user profile API docs"));
        }
    }

    @Nested
    class SortingGaps {

        @Test
        void sortByPriorityDescending() throws Exception {
            mockMvc.perform(get("/api/tickets")
                            .param("sortBy", "priority")
                            .param("direction", "desc"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$[0].priority").value("CRITICAL"))
                    .andExpect(jsonPath("$[1].priority").value("CRITICAL"));
        }

        @Test
        void sortByAssigneeAscending() throws Exception {
            mockMvc.perform(get("/api/tickets")
                            .param("sortBy", "assignee")
                            .param("direction", "asc"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$[0].assignee").value("alice"))
                    .andExpect(jsonPath("$[1].assignee").value("alice"));
        }

        @Test
        void invalidSortByReturnsBadRequest() throws Exception {
            mockMvc.perform(get("/api/tickets")
                            .param("sortBy", "nonexistent"))
                    .andExpect(status().isBadRequest());
        }

        @Test
        void invalidDirectionReturnsBadRequest() throws Exception {
            mockMvc.perform(get("/api/tickets")
                            .param("sortBy", "title")
                            .param("direction", "upward"))
                    .andExpect(status().isBadRequest());
        }
    }
}
