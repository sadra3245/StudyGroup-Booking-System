package se.yrgo.booking.Dto;

import java.time.LocalDateTime;

public record BookingDto(Long studentId, Long roomId, LocalDateTime startTime, LocalDateTime endTime) {
}
