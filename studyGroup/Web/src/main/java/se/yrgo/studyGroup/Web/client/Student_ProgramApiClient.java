package se.yrgo.studyGroup.Web.client;

import se.yrgo.studyGroup.Web.View.NewProgramRequest;
import se.yrgo.studyGroup.Web.View.NewStudentRequest;
import se.yrgo.studyGroup.Web.View.ProgramView;
import se.yrgo.studyGroup.Web.View.StudentView;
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

    public List<StudentView> callStu() {
        return restClient.get().uri("/students")
                .retrieve().body(new ParameterizedTypeReference<List<StudentView>>() {
        });

    }



    public void create(NewStudentRequest request){

        restClient.post().uri("/students").contentType(MediaType.APPLICATION_JSON).body(request).retrieve().toBodilessEntity();
    }

    public List<ProgramView> callPro() {
        return restClient.get().uri("/programs")
                .retrieve().body(new ParameterizedTypeReference<List<ProgramView>>() {
        });

    }

    public List<ProgramView> getPrograms() {
        return restClient.get().uri("/program")
                .retrieve()
                .body(new ParameterizedTypeReference<List<ProgramView>>() {});
    }

    public void createProgram(NewProgramRequest request) {
        restClient.post().uri("/program")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .toBodilessEntity();
    }

}
