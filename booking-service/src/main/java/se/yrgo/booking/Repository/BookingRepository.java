package se.yrgo.booking.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import se.yrgo.booking.Domain.Booking;

import java.time.LocalDateTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByStudentId(Long studentId);

    List<Booking> findByRoomId(Long roomId);

    // Aktiva bokningar i samma rum som overlappar den nya tiden (avbokade raknas inte).
    // excludeId = bokningen som andras (-1 vid ny bokning), sa att den inte krockar med sig sjalv.
    @Query("select b from Booking b where b.roomId = :roomId "
            + "and b.status <> se.yrgo.booking.Domain.BookingStatus.CANCELLED "
            + "and b.startTime < :endTime and b.endTime > :startTime and b.id <> :excludeId")
    List<Booking> findOverlapping(@Param("roomId") Long roomId,
                                  @Param("startTime") LocalDateTime startTime,
                                  @Param("endTime") LocalDateTime endTime,
                                  @Param("excludeId") Long excludeId);
}
