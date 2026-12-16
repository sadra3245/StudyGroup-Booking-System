package se.yrgo.studyGroup.Config;

import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import se.yrgo.studyGroup.Domain.Gender;
import se.yrgo.studyGroup.Domain.Program;
import se.yrgo.studyGroup.Domain.Student;
import se.yrgo.studyGroup.Dto.ProgramDto;
import  se.yrgo.studyGroup.Dto.StudentDto;
import se.yrgo.studyGroup.Repository.StudentRepository;
import se.yrgo.studyGroup.Service.ProgramService;
import se.yrgo.studyGroup.Service.StudentService;

@Component
public class DataLoader implements CommandLineRunner {

    private final StudentService studentService;
    private final ProgramService programService;
    private final StudentRepository studentRepository;

    public DataLoader(StudentService studentService, ProgramService programService, StudentRepository studentRepository) {
        this.studentService = studentService;
        this.programService = programService;
        this.studentRepository = studentRepository;
    }


    @Override
    public void run(String @NonNull ... args) throws Exception {

       Student sad =  studentService.createStudent(new StudentDto("Sadra", Gender.Male));
        studentService.createStudent(new StudentDto("Anna",Gender.Female));
        studentService.createStudent(new StudentDto("Adam",Gender.NonBinary));
        studentService.createStudent(new StudentDto("Joe",Gender.Unspecified));


        Program math = programService.createProgram(new ProgramDto("Math"));
        Program physics = programService.createProgram(new ProgramDto("Physics"));
        Program english =  programService.createProgram(new ProgramDto("English"));
        Program swedish = programService.createProgram(new ProgramDto("Swedish"));
        sad.setProgramName(swedish);
        studentRepository.save(sad);
    }
}
