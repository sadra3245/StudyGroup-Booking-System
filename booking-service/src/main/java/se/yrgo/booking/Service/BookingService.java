package se.yrgo.booking.Service;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import se.yrgo.booking.Client.RoomClient;
import se.yrgo.booking.Client.StudentClient;
import se.yrgo.booking.Domain.Booking;
import se.yrgo.booking.Domain.BookingLog;
import se.yrgo.booking.Domain.BookingStatus;
import se.yrgo.booking.Dto.BookingDetailsDto;
import se.yrgo.booking.Dto.BookingDto;
import se.yrgo.booking.Dto.RoomDto;
import se.yrgo.booking.Dto.StudentDto;
import se.yrgo.booking.Repository.BookingRepository;

import java.util.List;

@Service
@Slf4j
@Transactional
public class BookingService {

    private final BookingRepository bookingRepository;
    private final StudentClient studentClient;
    private final RoomClient roomClient;

    public BookingService(BookingRepository bookingRepository, StudentClient studentClient, RoomClient roomClient) {
        this.bookingRepository = bookingRepository;
        this.studentClient = studentClient;
        this.roomClient = roomClient;
    }

    public Booking createBooking(BookingDto dto) {
        checkBooking(dto, -1L);

        Booking booking = new Booking(dto.studentId(), dto.roomId(), dto.startTime(), dto.endTime());
        booking.getLogs().add(new BookingLog(booking, "CREATED"));
        log.info("Booking Created Successfully");
        return bookingRepository.save(booking);
    }

    public Booking updateBooking(Long id, BookingDto dto) {
        Booking booking = findBooking(id);
        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Bokningen ar avbokad");
        }
        checkBooking(dto, id);

        booking.setStudentId(dto.studentId());
        booking.setRoomId(dto.roomId());
        booking.setStartTime(dto.startTime());
        booking.setEndTime(dto.endTime());
        booking.getLogs().add(new BookingLog(booking, "UPDATED"));
        return bookingRepository.save(booking);
    }

    public Booking cancelBooking(Long id) {
        Booking booking = findBooking(id);
        booking.setStatus(BookingStatus.CANCELLED);
        booking.getLogs().add(new BookingLog(booking, "CANCELLED"));
        return bookingRepository.save(booking);
    }

    public BookingDetailsDto getBookingDetails(Long id) {
        Booking booking = findBooking(id);
        StudentDto student = studentClient.getStudent(booking.getStudentId());
        RoomDto room = roomClient.getRoom(booking.getRoomId());
        return new BookingDetailsDto(booking.getId(), student.name(), room.name(),
                booking.getStartTime(), booking.getEndTime(), booking.getStatus(), booking.getLogs());
    }

    public List<Booking> getBookingsByStudent(Long studentId) {
        return bookingRepository.findByStudentId(studentId);
    }

    public List<Booking> getBookingsByRoom(Long roomId) {
        return bookingRepository.findByRoomId(roomId);
    }

    private Booking findBooking(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Bokning " + id + " finns inte"));
    }

    // Kollar tider, att studenten och rummet finns och att rummet inte redan ar bokat
    private void checkBooking(BookingDto dto, Long excludeId) {
        if (!dto.endTime().isAfter(dto.startTime())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Sluttiden maste vara efter starttiden");
        }
        studentClient.getStudent(dto.studentId());
        roomClient.getRoom(dto.roomId());
        if (!bookingRepository.findOverlapping(dto.roomId(), dto.startTime(), dto.endTime(), excludeId).isEmpty()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Rummet ar redan bokat under den tiden");
        }
    }
}
