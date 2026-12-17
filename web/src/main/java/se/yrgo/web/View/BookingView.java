package se.yrgo.web.View;

public record BookingView(Long id, Long studentId, Long roomId, String startTime, String endTime, String status) {
}
