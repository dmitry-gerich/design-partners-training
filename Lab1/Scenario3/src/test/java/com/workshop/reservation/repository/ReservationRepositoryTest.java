package com.workshop.reservation.repository;

import com.workshop.reservation.entity.Reservation;
import com.workshop.reservation.entity.Room;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@TestPropertySource(properties = "spring.sql.init.mode=never")
@Transactional
class ReservationRepositoryTest {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    private Room room;

    @BeforeEach
    void setUp() {
        room = roomRepository.save(new Room("TestRoom", "Floor 1", 8));
        reservationRepository.save(new Reservation(room, "Standup", "alice@test.com",
                LocalDateTime.of(2025, 7, 1, 9, 0),
                LocalDateTime.of(2025, 7, 1, 10, 0)));
        reservationRepository.save(new Reservation(room, "Retro", "bob@test.com",
                LocalDateTime.of(2025, 7, 1, 11, 0),
                LocalDateTime.of(2025, 7, 1, 12, 0)));
    }

    @Test
    void findByRoomId_returnsReservationsForRoom() {
        List<Reservation> results = reservationRepository.findByRoomId(room.getId());
        assertThat(results).hasSize(2);
    }

    @Test
    void findOverlapping_detectsOverlap() {
        List<Reservation> results = reservationRepository.findOverlapping(
                room.getId(),
                LocalDateTime.of(2025, 7, 1, 9, 30),
                LocalDateTime.of(2025, 7, 1, 10, 30));
        assertThat(results).hasSize(1);
        assertThat(results.getFirst().getTitle()).isEqualTo("Standup");
    }

    @Test
    void findOverlapping_detectsMultipleOverlaps() {
        List<Reservation> results = reservationRepository.findOverlapping(
                room.getId(),
                LocalDateTime.of(2025, 7, 1, 8, 0),
                LocalDateTime.of(2025, 7, 1, 13, 0));
        assertThat(results).hasSize(2);
    }

    @Test
    void findOverlapping_adjacentNotConsideredOverlapping() {
        List<Reservation> results = reservationRepository.findOverlapping(
                room.getId(),
                LocalDateTime.of(2025, 7, 1, 10, 0),
                LocalDateTime.of(2025, 7, 1, 11, 0));
        assertThat(results).isEmpty();
    }

    @Test
    void findOverlapping_noMatchForDifferentRoom() {
        Room otherRoom = roomRepository.save(new Room("Other", "Floor 2", 4));
        List<Reservation> results = reservationRepository.findOverlapping(
                otherRoom.getId(),
                LocalDateTime.of(2025, 7, 1, 9, 0),
                LocalDateTime.of(2025, 7, 1, 10, 0));
        assertThat(results).isEmpty();
    }

    @Test
    void findOverlappingExcluding_excludesSelf() {
        Reservation existing = reservationRepository.findByRoomId(room.getId()).stream()
                .filter(r -> r.getTitle().equals("Standup"))
                .findFirst().orElseThrow();

        List<Reservation> results = reservationRepository.findOverlappingExcluding(
                room.getId(),
                LocalDateTime.of(2025, 7, 1, 9, 0),
                LocalDateTime.of(2025, 7, 1, 10, 0),
                existing.getId());
        assertThat(results).isEmpty();
    }

    @Test
    void findOverlappingExcluding_findsOtherConflicts() {
        Reservation standup = reservationRepository.findByRoomId(room.getId()).stream()
                .filter(r -> r.getTitle().equals("Standup"))
                .findFirst().orElseThrow();

        List<Reservation> results = reservationRepository.findOverlappingExcluding(
                room.getId(),
                LocalDateTime.of(2025, 7, 1, 9, 0),
                LocalDateTime.of(2025, 7, 1, 12, 0),
                standup.getId());
        assertThat(results).hasSize(1);
        assertThat(results.getFirst().getTitle()).isEqualTo("Retro");
    }
}
