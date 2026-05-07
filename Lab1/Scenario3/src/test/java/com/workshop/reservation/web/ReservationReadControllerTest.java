package com.workshop.reservation.web;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ReservationReadControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void listReservations_returnsSeededReservations() throws Exception {
        mockMvc.perform(get("/api/reservations"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(4)));
    }

    @Test
    void getReservation_returnsById() throws Exception {
        mockMvc.perform(get("/api/reservations/100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title", is("Sprint Planning")))
                .andExpect(jsonPath("$.roomName", is("Atlas")));
    }

    @Test
    void getReservation_returns404ForUnknownId() throws Exception {
        mockMvc.perform(get("/api/reservations/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void listByRoom_returnsReservationsForRoom() throws Exception {
        mockMvc.perform(get("/api/reservations/room/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    void listByRoom_returnsEmptyForRoomWithNoReservations() throws Exception {
        mockMvc.perform(get("/api/reservations/room/4"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }
}
