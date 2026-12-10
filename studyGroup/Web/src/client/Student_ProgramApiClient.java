package client;

import View.NewStudentRequest;
import View.StudentView;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class Student_ProgramApiClient {

    private final RestClient restClient;


    public Student_ProgramApiClient(@Value("${services.student.url}") String baseUrl) {
        this.restClient = RestClient.create(baseUrl);
    }

    public List<StudentView> getall() {
        return restClient.get().uri("/students").retrieve().body(new ParameterizedTypeReference<List<StudentView>>() {
        });

    }

    public void create(NewStudentRequest request){

        restClient.post().uri("/studens").contentType(MediaType.APPLICATION_JSON).body(request).retrieve().toBodilessEntity();
    }



}
