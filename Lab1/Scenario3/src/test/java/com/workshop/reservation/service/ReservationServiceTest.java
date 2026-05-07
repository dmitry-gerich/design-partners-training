package com.workshop.reservation.service;

import com.workshop.reservation.entity.Reservation;
import com.workshop.reservation.exception.ReservationConflictException;
import com.workshop.reservation.exception.ReservationNotFoundException;
import com.workshop.reservation.web.CreateReservationRequest;
import com.workshop.reservation.web.RescheduleReservationRequest;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class ReservationServiceTest {

    @Autowired
    private ReservationService reservationService;

    private static final LocalDateTime FUTURE_BASE = LocalDateTime.of(2099, 1, 15, 10, 0);

    @Test
    void create_persistsAndReturnsReservation() {
        var request = new CreateReservationRequest(
                1L, "Team Sync", "eve@example.com",
                FUTURE_BASE, FUTURE_BASE.plusHours(1));

        Reservation result = reservationService.create(request);

        assertThat(result.getId()).isNotNull();
        assertThat(result.getTitle()).isEqualTo("Team Sync");
        assertThat(result.getRoom().getId()).isEqualTo(1L);
        assertThat(reservationService.findById(result.getId())).isPresent();
    }

    @Test
    void create_rejectsOverlappingReservation() {
        var first = new CreateReservationRequest(
                4L, "Meeting A", "eve@example.com",
                FUTURE_BASE, FUTURE_BASE.plusHours(1));
        reservationService.create(first);

        var overlapping = new CreateReservationRequest(
                4L, "Meeting B", "frank@example.com",
                FUTURE_BASE.plusMinutes(30), FUTURE_BASE.plusMinutes(90));

        assertThatThrownBy(() -> reservationService.create(overlapping))
                .isInstanceOf(ReservationConflictException.class);
    }

    @Test
    void create_allowsAdjacentReservations() {
        var first = new CreateReservationRequest(
                4L, "Meeting A", "eve@example.com",
                FUTURE_BASE, FUTURE_BASE.plusHours(1));
        var adjacent = new CreateReservationRequest(
                4L, "Meeting B", "frank@example.com",
                FUTURE_BASE.plusHours(1), FUTURE_BASE.plusHours(2));

        reservationService.create(first);
        Reservation second = reservationService.create(adjacent);

        assertThat(second.getId()).isNotNull();
    }

    @Test
    void create_allowsSameTimeOnDifferentRooms() {
        var roomOne = new CreateReservationRequest(
                3L, "Meeting X", "eve@example.com",
                FUTURE_BASE, FUTURE_BASE.plusHours(1));
        var roomTwo = new CreateReservationRequest(
                4L, "Meeting Y", "frank@example.com",
                FUTURE_BASE, FUTURE_BASE.plusHours(1));

        Reservation r1 = reservationService.create(roomOne);
        Reservation r2 = reservationService.create(roomTwo);

        assertThat(r1.getId()).isNotNull();
        assertThat(r2.getId()).isNotNull();
    }

    @Test
    void reschedule_updatesTimeRange() {
        var request = new CreateReservationRequest(
                4L, "Movable", "eve@example.com",
                FUTURE_BASE, FUTURE_BASE.plusHours(1));
        Reservation created = reservationService.create(request);

        LocalDateTime newStart = FUTURE_BASE.plusHours(3);
        LocalDateTime newEnd = FUTURE_BASE.plusHours(4);
        var reschedule = new RescheduleReservationRequest(newStart, newEnd);

        Reservation updated = reservationService.reschedule(created.getId(), reschedule);

        assertThat(updated.getStartTime()).isEqualTo(newStart);
        assertThat(updated.getEndTime()).isEqualTo(newEnd);
    }

    @Test
    void reschedule_rejectsConflictWithExistingReservation() {
        var first = new CreateReservationRequest(
                4L, "Anchor", "eve@example.com",
                FUTURE_BASE, FUTURE_BASE.plusHours(1));
        reservationService.create(first);

        var second = new CreateReservationRequest(
                4L, "Mobile", "frank@example.com",
                FUTURE_BASE.plusHours(2), FUTURE_BASE.plusHours(3));
        Reservation mobile = reservationService.create(second);

        var conflicting = new RescheduleReservationRequest(
                FUTURE_BASE.plusMinutes(30), FUTURE_BASE.plusMinutes(90));

        assertThatThrownBy(() -> reservationService.reschedule(mobile.getId(), conflicting))
                .isInstanceOf(ReservationConflictException.class);
    }

    @Test
    void reschedule_allowsKeepingSameSlot() {
        var request = new CreateReservationRequest(
                4L, "Stable", "eve@example.com",
                FUTURE_BASE, FUTURE_BASE.plusHours(1));
        Reservation created = reservationService.create(request);

        var sameSlot = new RescheduleReservationRequest(FUTURE_BASE, FUTURE_BASE.plusHours(1));

        Reservation updated = reservationService.reschedule(created.getId(), sameSlot);
        assertThat(updated.getId()).isEqualTo(created.getId());
    }

    @Test
    void reschedule_throwsForNonExistentReservation() {
        var request = new RescheduleReservationRequest(FUTURE_BASE, FUTURE_BASE.plusHours(1));

        assertThatThrownBy(() -> reservationService.reschedule(999999L, request))
                .isInstanceOf(ReservationNotFoundException.class);
    }

    @Test
    void concurrentCreate_sameRoomSameSlot_onlyOneSucceeds() throws InterruptedException {
        int threadCount = 10;
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);

        List<Callable<Reservation>> tasks = new ArrayList<>();
        for (int i = 0; i < threadCount; i++) {
            final int idx = i;
            tasks.add(() -> reservationService.create(new CreateReservationRequest(
                    4L, "Race " + idx, "racer" + idx + "@example.com",
                    FUTURE_BASE.plusHours(5), FUTURE_BASE.plusHours(6))));
        }

        List<Future<Reservation>> futures = executor.invokeAll(tasks);
        executor.shutdown();

        long successes = 0;
        long conflicts = 0;
        for (Future<Reservation> f : futures) {
            try {
                f.get();
                successes++;
            } catch (ExecutionException e) {
                if (e.getCause() instanceof ReservationConflictException) {
                    conflicts++;
                } else {
                    throw new AssertionError("Unexpected exception", e.getCause());
                }
            }
        }

        assertThat(successes).isEqualTo(1);
        assertThat(conflicts).isEqualTo(threadCount - 1);
    }

    @Test
    void concurrentCreate_differentRooms_allSucceed() throws InterruptedException {
        Long[] roomIds = {1L, 2L, 3L, 4L};
        ExecutorService executor = Executors.newFixedThreadPool(roomIds.length);

        List<Callable<Reservation>> tasks = new ArrayList<>();
        for (Long roomId : roomIds) {
            tasks.add(() -> reservationService.create(new CreateReservationRequest(
                    roomId, "Parallel " + roomId, "p" + roomId + "@example.com",
                    FUTURE_BASE.plusHours(7), FUTURE_BASE.plusHours(8))));
        }

        List<Future<Reservation>> futures = executor.invokeAll(tasks);
        executor.shutdown();

        long successes = 0;
        for (Future<Reservation> f : futures) {
            try {
                f.get();
                successes++;
            } catch (ExecutionException e) {
                throw new AssertionError("Should not fail for different rooms", e.getCause());
            }
        }

        assertThat(successes).isEqualTo(roomIds.length);
    }
}
