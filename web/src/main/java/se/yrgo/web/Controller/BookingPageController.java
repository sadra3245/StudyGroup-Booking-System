package se.yrgo.web.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import se.yrgo.web.View.BookingView;
import se.yrgo.web.View.NewBookingRequest;
import se.yrgo.web.View.RoomView;
import se.yrgo.web.View.StudentView;
import se.yrgo.web.client.BookingApiClient;
import se.yrgo.web.client.RoomApiClient;
import se.yrgo.web.client.Student_ProgramApiClient;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/bookings")
public class BookingPageController {

    private final BookingApiClient bookings;
    private final Student_ProgramApiClient students;
    private final RoomApiClient rooms;

    public BookingPageController(BookingApiClient bookings, Student_ProgramApiClient students, RoomApiClient rooms) {
        this.bookings = bookings;
        this.students = students;
        this.rooms = rooms;
    }

    @GetMapping
    public String showBookings(@RequestParam(required = false) Long studentId,
                               @RequestParam(required = false) Long roomId, Model model) {
        List<StudentView> studentList = students.getStudents();
        List<RoomView> roomList = rooms.getRooms(null, null);

        // Booking sparar bara id, sa vi slar upp namnen har
        Map<Long, String> studentNames = new HashMap<>();
        for (StudentView s : studentList) {
            studentNames.put(s.id(), s.name());
        }
        Map<Long, String> roomNames = new HashMap<>();
        for (RoomView r : roomList) {
            roomNames.put(r.id(), r.name());
        }

        List<BookingView> bookingList = List.of();
        try {
            if (studentId != null) {
                bookingList = bookings.getByStudent(studentId);
            } else if (roomId != null) {
                bookingList = bookings.getByRoom(roomId);
            }
        } catch (RestClientException e) {
            model.addAttribute("error", "Could not load bookings. Make sure booking-service is running.");
        }

        model.addAttribute("students", studentList);
        model.addAttribute("rooms", roomList);
        model.addAttribute("studentNames", studentNames);
        model.addAttribute("roomNames", roomNames);
        model.addAttribute("bookings", bookingList);
        model.addAttribute("studentId", studentId);
        model.addAttribute("roomId", roomId);
        return "bookings";
    }

    @PostMapping
    public String createBooking(@RequestParam Long studentId, @RequestParam Long roomId,
                                @RequestParam String startTime, @RequestParam String endTime,
                                RedirectAttributes redirect) {
        try {
            bookings.create(new NewBookingRequest(studentId, roomId, startTime, endTime));
        } catch (RestClientResponseException e) {
            redirect.addFlashAttribute("error", errorText(e.getStatusCode().value()));
        } catch (RestClientException e) {
            redirect.addFlashAttribute("error", "Booking service is not available.");
        }
        return "redirect:/bookings?studentId=" + studentId;
    }

    @PostMapping("/{id}/cancel")
    public String cancelBooking(@PathVariable Long id,
                                @RequestParam(required = false) Long studentId,
                                @RequestParam(required = false) Long roomId,
                                RedirectAttributes redirect) {
        try {
            bookings.cancel(id);
        } catch (RestClientException e) {
            redirect.addFlashAttribute("error", "Could not cancel the booking.");
        }
        if (roomId != null) {
            return "redirect:/bookings?roomId=" + roomId;
        }
        return studentId != null ? "redirect:/bookings?studentId=" + studentId : "redirect:/bookings";
    }

    private String errorText(int status) {
        return switch (status) {
            case 409 -> "The room is already booked at that time.";
            case 404 -> "The student or the room does not exist.";
            case 400 -> "The end time must be after the start time.";
            default -> "Could not create the booking.";
        };
    }
}
