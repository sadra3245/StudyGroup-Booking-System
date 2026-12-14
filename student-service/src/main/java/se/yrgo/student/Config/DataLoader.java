package se.yrgo.student.Config;

import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import se.yrgo.student.Domain.Gender;
import se.yrgo.student.Dto.ProgramDto;
import  se.yrgo.student.Dto.StudentDto;
import se.yrgo.student.Service.ProgramService;
import se.yrgo.student.Service.StudentService;

@Component
public class DataLoader implements CommandLineRunner {

    private final StudentService studentService;
    private final ProgramService programService;
    public DataLoader(StudentService studentService, ProgramService programService) {
        this.studentService = studentService;
        this.programService = programService;
    }


    @Override
    public void run(String @NonNull ... args) throws Exception {

        studentService.createStudent(new StudentDto("Sadra", Gender.Male));
        studentService.createStudent(new StudentDto("Anna",Gender.Female));
        studentService.createStudent(new StudentDto("Adam",Gender.NonBinary));
        studentService.createStudent(new StudentDto("Joe",Gender.Unspecified));


        programService.createProgram(new ProgramDto("Math"));
        programService.createProgram(new ProgramDto("Physics"));
        programService.createProgram(new ProgramDto("English"));
        programService.createProgram(new ProgramDto("Swedish"));


    }
}
