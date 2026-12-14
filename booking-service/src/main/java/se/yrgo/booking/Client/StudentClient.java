package se.yrgo.booking.Client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;
import se.yrgo.booking.Dto.StudentDto;

@Service
public class StudentClient {

    private final RestClient restClient;

    public StudentClient(@Value("${services.student.url}") String baseUrl) {
        this.restClient = RestClient.create(baseUrl);
    }

    public StudentDto getStudent(Long id) {
        try {
            return restClient.get().uri("/students/{id}", id).retrieve().body(StudentDto.class);
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student " + id + " finns inte");
        }
    }
}
