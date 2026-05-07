package com.workshop.reservation.web;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class ReservationMutationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void createReservation_returns201() throws Exception {
        String body = """
                {
                    "roomId": 4,
                    "title": "Planning",
                    "organizer": "eve@example.com",
                    "startTime": "2099-03-15T10:00:00",
                    "endTime": "2099-03-15T11:00:00"
                }
                """;

        mockMvc.perform(post("/api/reservations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.title", is("Planning")))
                .andExpect(jsonPath("$.roomId", is(4)));
    }

    @Test
    void createReservation_returns409onConflict() throws Exception {
        String first = """
                {
                    "roomId": 4,
                    "title": "First",
                    "organizer": "eve@example.com",
                    "startTime": "2099-04-01T10:00:00",
                    "endTime": "2099-04-01T11:00:00"
                }
                """;

        mockMvc.perform(post("/api/reservations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(first))
                .andExpect(status().isCreated());

        String conflicting = """
                {
                    "roomId": 4,
                    "title": "Second",
                    "organizer": "frank@example.com",
                    "startTime": "2099-04-01T10:30:00",
                    "endTime": "2099-04-01T11:30:00"
                }
                """;

        mockMvc.perform(post("/api/reservations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(conflicting))
                .andExpect(status().isConflict());
    }

    @Test
    void rescheduleReservation_returns200() throws Exception {
        String createBody = """
                {
                    "roomId": 4,
                    "title": "Movable",
                    "organizer": "eve@example.com",
                    "startTime": "2099-05-01T10:00:00",
                    "endTime": "2099-05-01T11:00:00"
                }
                """;

        String createResult = mockMvc.perform(post("/api/reservations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createBody))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        String id = com.fasterxml.jackson.databind.ObjectMapper
                .class.getDeclaredConstructor().newInstance()
                .readTree(createResult).get("id").asText();

        String rescheduleBody = """
                {
                    "newStartTime": "2099-05-01T14:00:00",
                    "newEndTime": "2099-05-01T15:00:00"
                }
                """;

        mockMvc.perform(put("/api/reservations/" + id + "/reschedule")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(rescheduleBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.startTime", is("2099-05-01T14:00:00")))
                .andExpect(jsonPath("$.endTime", is("2099-05-01T15:00:00")));
    }
}
