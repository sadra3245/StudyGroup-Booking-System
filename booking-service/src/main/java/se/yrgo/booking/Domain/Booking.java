package se.yrgo.booking.Domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Entity
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long studentId;
    private Long roomId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    @Enumerated(EnumType.STRING)
    private BookingStatus status;
    @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL)
    private List<BookingLog> logs = new ArrayList<>();

    public Booking(Long studentId, Long roomId, LocalDateTime startTime, LocalDateTime endTime) {
        this.studentId = studentId;
        this.roomId = roomId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = BookingStatus.CONFIRMED;
    }

    public Booking() {

    }
}
