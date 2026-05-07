package com.workshop.reservation.web;

import com.workshop.reservation.entity.Reservation;
import java.time.LocalDateTime;

public record ReservationResponse(
        Long id,
        Long roomId,
        String roomName,
        String title,
        String organizer,
        LocalDateTime startTime,
        LocalDateTime endTime
) {
    public static ReservationResponse from(Reservation reservation) {
        return new ReservationResponse(
                reservation.getId(),
                reservation.getRoom().getId(),
                reservation.getRoom().getName(),
                reservation.getTitle(),
                reservation.getOrganizer(),
                reservation.getStartTime(),
                reservation.getEndTime()
        );
    }
}
