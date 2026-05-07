package com.workshop.reservation.service;

import com.workshop.reservation.entity.Reservation;
import com.workshop.reservation.repository.ReservationRepository;
import com.workshop.reservation.web.CreateReservationRequest;
import com.workshop.reservation.web.RescheduleReservationRequest;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final OverlapValidator overlapValidator;

    public ReservationService(ReservationRepository reservationRepository,
                              OverlapValidator overlapValidator) {
        this.reservationRepository = reservationRepository;
        this.overlapValidator = overlapValidator;
    }

    @Transactional(readOnly = true)
    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Reservation> findById(Long id) {
        return reservationRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Reservation> findByRoomId(Long roomId) {
        return reservationRepository.findByRoomId(roomId);
    }

    public Reservation create(CreateReservationRequest request) {
        throw new UnsupportedOperationException("Reservation creation not yet implemented");
    }

    public Reservation reschedule(Long reservationId, RescheduleReservationRequest request) {
        throw new UnsupportedOperationException("Reservation rescheduling not yet implemented");
    }
}
