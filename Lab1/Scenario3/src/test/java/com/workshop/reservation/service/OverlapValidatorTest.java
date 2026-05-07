package com.workshop.reservation.service;

import com.workshop.reservation.entity.Reservation;
import com.workshop.reservation.entity.Room;
import com.workshop.reservation.repository.ReservationRepository;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OverlapValidatorTest {

    @Mock
    private ReservationRepository reservationRepository;

    @InjectMocks
    private OverlapValidator overlapValidator;

    private static final LocalDateTime BASE = LocalDateTime.of(2025, 7, 1, 9, 0);

    @Test
    void hasConflict_returnsTrueWhenOverlapExists() {
        Room room = new Room("R", "L", 4);
        when(reservationRepository.findOverlapping(eq(1L), any(), any()))
                .thenReturn(List.of(new Reservation(room, "X", "o@t.com", BASE, BASE.plusHours(1))));

        assertThat(overlapValidator.hasConflict(1L, BASE, BASE.plusHours(1))).isTrue();
    }

    @Test
    void hasConflict_returnsFalseWhenNoOverlap() {
        when(reservationRepository.findOverlapping(eq(1L), any(), any()))
                .thenReturn(Collections.emptyList());

        assertThat(overlapValidator.hasConflict(1L, BASE, BASE.plusHours(1))).isFalse();
    }

    @Test
    void hasConflictExcluding_excludesSelfAndReturnsFalse() {
        when(reservationRepository.findOverlappingExcluding(eq(1L), any(), any(), eq(99L)))
                .thenReturn(Collections.emptyList());

        assertThat(overlapValidator.hasConflictExcluding(1L, BASE, BASE.plusHours(1), 99L)).isFalse();
    }

    @Test
    void hasConflictExcluding_returnsTrueWhenOtherConflictExists() {
        Room room = new Room("R", "L", 4);
        when(reservationRepository.findOverlappingExcluding(eq(1L), any(), any(), eq(99L)))
                .thenReturn(List.of(new Reservation(room, "Y", "o@t.com", BASE, BASE.plusHours(1))));

        assertThat(overlapValidator.hasConflictExcluding(1L, BASE, BASE.plusHours(1), 99L)).isTrue();
    }
}
