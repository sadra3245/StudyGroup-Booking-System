package se.yrgo.booking.Dto;

import se.yrgo.booking.Domain.BookingLog;
import se.yrgo.booking.Domain.BookingStatus;

import java.time.LocalDateTime;
import java.util.List;

public record BookingDetailsDto(Long id, String studentName, String roomName,
                                LocalDateTime startTime, LocalDateTime endTime,
                                BookingStatus status, List<BookingLog> logs) {
}
