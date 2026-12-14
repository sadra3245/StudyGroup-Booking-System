package se.yrgo.booking.Controller;

import org.springframework.web.bind.annotation.*;
import se.yrgo.booking.Domain.Booking;
import se.yrgo.booking.Dto.BookingDetailsDto;
import se.yrgo.booking.Dto.BookingDto;
import se.yrgo.booking.Service.BookingService;

import java.util.List;

@RestController
@RequestMapping("/bookings")
@CrossOrigin
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public Booking createBooking(@RequestBody BookingDto dto) {
        return bookingService.createBooking(dto);
    }

    @PutMapping("/{id}")
    public Booking updateBooking(@PathVariable Long id, @RequestBody BookingDto dto) {
        return bookingService.updateBooking(id, dto);
    }

    @DeleteMapping("/{id}")
    public Booking cancelBooking(@PathVariable Long id) {
        return bookingService.cancelBooking(id);
    }

    @GetMapping("/{id}")
    public BookingDetailsDto getBookingDetails(@PathVariable Long id) {
        return bookingService.getBookingDetails(id);
    }

    @GetMapping("/student/{studentId}")
    public List<Booking> getBookingsByStudent(@PathVariable Long studentId) {
        return bookingService.getBookingsByStudent(studentId);
    }

    @GetMapping("/room/{roomId}")
    public List<Booking> getBookingsByRoom(@PathVariable Long roomId) {
        return bookingService.getBookingsByRoom(roomId);
    }
}
