package se.yrgo.booking.Domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@Entity
public class BookingLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "booking_id")
    @JsonIgnore
    private Booking booking;
    private LocalDateTime loggedAt;
    private String event;

    public BookingLog(Booking booking, String event) {
        this.booking = booking;
        this.event = event;
        this.loggedAt = LocalDateTime.now();
    }

    public BookingLog() {

    }
}
