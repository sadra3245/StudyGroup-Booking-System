package se.yrgo.student.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import se.yrgo.student.Domain.Gender;
import se.yrgo.student.Domain.Student;
import se.yrgo.student.Dto.StudentDto;
import se.yrgo.student.Repository.ProgramRepository;
import se.yrgo.student.Repository.StudentRepository;
import se.yrgo.student.Service.StudentService;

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

        return ResponseEntity.ok(studentService.getListOfStudents().getBody());
    }

    @GetMapping("/students-and-programs")
    public ResponseEntity<List<Object[]>> getListOfStudentsAndTheirProgram() {
        return ResponseEntity.ok(studentService.getListOfStudentsAndTheirProgram().getBody());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudent(id));
    }

    @PostMapping("/{studentId}/program/{programId}")
    public ResponseEntity<Student> assignProgram(@PathVariable Long studentId, @PathVariable Long programId) {
        return ResponseEntity.ok(studentService.assignProgram(studentId, programId));
    }
    


}
