package se.yrgo.web.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import se.yrgo.web.View.BookingView;
import se.yrgo.web.View.NewBookingRequest;

import java.util.List;

@Service
public class BookingApiClient {

    private final RestClient restClient;

    public BookingApiClient(@Value("${services.booking.url}") String baseUrl) {
        this.restClient = RestClient.create(baseUrl);
    }

    public List<BookingView> getByStudent(Long studentId) {
        return restClient.get().uri("/bookings/student/{id}", studentId)
                .retrieve()
                .body(new ParameterizedTypeReference<List<BookingView>>() {});
    }

    public List<BookingView> getByRoom(Long roomId) {
        return restClient.get().uri("/bookings/room/{id}", roomId)
                .retrieve()
                .body(new ParameterizedTypeReference<List<BookingView>>() {});
    }

    public void create(NewBookingRequest request) {
        restClient.post().uri("/bookings")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .toBodilessEntity();
    }

    public void cancel(Long id) {
        restClient.delete().uri("/bookings/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }
}
