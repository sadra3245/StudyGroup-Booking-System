package se.yrgo.booking.Client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;
import se.yrgo.booking.Dto.RoomDto;

@Service
public class RoomClient {

    private final RestClient restClient;

    public RoomClient(@Value("${services.room.url}") String baseUrl) {
        this.restClient = RestClient.create(baseUrl);
    }

    public RoomDto getRoom(Long id) {
        try {
            return restClient.get().uri("/rooms/{id}", id).retrieve().body(RoomDto.class);
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Rum " + id + " finns inte");
        }
    }
}
