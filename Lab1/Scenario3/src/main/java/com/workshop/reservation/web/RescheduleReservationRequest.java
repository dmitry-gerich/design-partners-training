package com.workshop.reservation.web;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record RescheduleReservationRequest(
        @NotNull @Future LocalDateTime newStartTime,
        @NotNull @Future LocalDateTime newEndTime
) {
}
