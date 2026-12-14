package se.yrgo.studyGroup.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import se.yrgo.studyGroup.Domain.Gender;
import se.yrgo.studyGroup.Domain.Student;
import se.yrgo.studyGroup.Dto.StudentDto;
import se.yrgo.studyGroup.Repository.ProgramRepository;
import se.yrgo.studyGroup.Repository.StudentRepository;
import se.yrgo.studyGroup.Service.StudentService;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {

   private final StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }


    @PostMapping("")
    public ResponseEntity<Student> createStudent(@RequestBody StudentDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createStudent(dto));
    }

    @GetMapping("")
    public ResponseEntity<List<Student>> getListOfStudents() {

        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.getListOfStudents().getBody());
    }

    @GetMapping("/students-and-programs")
    public ResponseEntity<List<Object[]>> getListOfStudentsAndTheirProgram() {
        return ResponseEntity.ok(studentService.getListOfStudentsAndTheirProgram().getBody());
    }




}
