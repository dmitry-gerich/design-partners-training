package com.workshop.reservation.repository;

import com.workshop.reservation.entity.Reservation;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByRoomId(Long roomId);

    @Query("""
            SELECT r FROM Reservation r
            WHERE r.room.id = :roomId
              AND r.startTime < :end
              AND r.endTime > :start
            """)
    List<Reservation> findOverlapping(@Param("roomId") Long roomId,
                                      @Param("start") LocalDateTime start,
                                      @Param("end") LocalDateTime end);

    @Query("""
            SELECT r FROM Reservation r
            WHERE r.room.id = :roomId
              AND r.startTime < :end
              AND r.endTime > :start
              AND r.id <> :excludeId
            """)
    List<Reservation> findOverlappingExcluding(@Param("roomId") Long roomId,
                                               @Param("start") LocalDateTime start,
                                               @Param("end") LocalDateTime end,
                                               @Param("excludeId") Long excludeId);
}
