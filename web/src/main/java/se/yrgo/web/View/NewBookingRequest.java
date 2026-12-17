package se.yrgo.web.View;

public record NewBookingRequest(Long studentId, Long roomId, String startTime, String endTime) {
}
