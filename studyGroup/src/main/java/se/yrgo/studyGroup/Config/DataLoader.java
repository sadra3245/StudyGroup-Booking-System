package se.yrgo.studyGroup.Config;

import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import se.yrgo.studyGroup.Domain.Gender;
import se.yrgo.studyGroup.Dto.StudentDto;
import se.yrgo.studyGroup.Service.StudentService;

@Component
public class DataLoader implements CommandLineRunner {

    private final StudentService studentService;

    public DataLoader(StudentService studentService) {
        this.studentService = studentService;
    }


    @Override
    public void run(String @NonNull ... args) throws Exception {

        studentService.createStudent(new StudentDto("Sadra", Gender.Male));
        studentService.createStudent(new StudentDto("Anna",Gender.Female));
    }
}
