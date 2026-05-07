package com.workshop.reservation.service;

import com.workshop.reservation.repository.ReservationRepository;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

@Component
public class OverlapValidator {

    private final ReservationRepository reservationRepository;

    public OverlapValidator(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public boolean hasConflict(Long roomId, LocalDateTime start, LocalDateTime end) {
        return !reservationRepository.findOverlapping(roomId, start, end).isEmpty();
    }

    public boolean hasConflictExcluding(Long roomId, LocalDateTime start, LocalDateTime end,
                                        Long excludeReservationId) {
        return !reservationRepository.findOverlappingExcluding(roomId, start, end,
                excludeReservationId).isEmpty();
    }
}
