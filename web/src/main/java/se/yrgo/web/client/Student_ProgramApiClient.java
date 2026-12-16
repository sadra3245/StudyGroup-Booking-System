package se.yrgo.web.client;

import se.yrgo.web.View.NewProgramRequest;
import se.yrgo.web.View.NewStudentRequest;
import se.yrgo.web.View.ProgramView;
import se.yrgo.web.View.StudentView;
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

    public List<StudentView> getStudents() {
        return restClient.get().uri("/students").retrieve().body(new ParameterizedTypeReference<List<StudentView>>() {
        });

    }

    public void create(NewStudentRequest request){

        restClient.post().uri("/students").contentType(MediaType.APPLICATION_JSON).body(request).retrieve().toBodilessEntity();
    }



    public List<ProgramView> getPrograms() {
        return restClient.get().uri("/programs")
                .retrieve()
                .body(new ParameterizedTypeReference<List<ProgramView>>() {});
    }

    public void createProgram(NewProgramRequest request) {
        restClient.post().uri("/programs")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .toBodilessEntity();
    }

    public void assignProgram(Long studentId, Long programId) {
        restClient.post()
                .uri("/students/{studentId}/program/{programId}", studentId, programId)
                .retrieve()
                .toBodilessEntity();
    }


}
