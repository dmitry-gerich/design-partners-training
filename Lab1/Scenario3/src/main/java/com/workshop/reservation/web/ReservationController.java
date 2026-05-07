package com.workshop.reservation.web;

import com.workshop.reservation.entity.Reservation;
import com.workshop.reservation.exception.ReservationNotFoundException;
import com.workshop.reservation.service.ReservationService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping
    public List<ReservationResponse> listReservations() {
        return reservationService.findAll().stream()
                .map(ReservationResponse::from)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservationResponse> getReservation(@PathVariable Long id) {
        return reservationService.findById(id)
                .map(ReservationResponse::from)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ReservationNotFoundException(id));
    }

    @GetMapping("/room/{roomId}")
    public List<ReservationResponse> listByRoom(@PathVariable Long roomId) {
        return reservationService.findByRoomId(roomId).stream()
                .map(ReservationResponse::from)
                .toList();
    }

    @PostMapping
    public ResponseEntity<ReservationResponse> createReservation(
            @Valid @RequestBody CreateReservationRequest request) {
        Reservation created = reservationService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ReservationResponse.from(created));
    }

    @PutMapping("/{id}/reschedule")
    public ResponseEntity<ReservationResponse> rescheduleReservation(
            @PathVariable Long id,
            @Valid @RequestBody RescheduleReservationRequest request) {
        Reservation updated = reservationService.reschedule(id, request);
        return ResponseEntity.ok(ReservationResponse.from(updated));
    }
}
