package se.yrgo.StudyGroup_Program.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import se.yrgo.StudyGroup_Program.Domain.Student;
import se.yrgo.StudyGroup_Program.Repository.ProgramRepository;
import se.yrgo.StudyGroup_Program.Repository.StudentRepository;
import se.yrgo.StudyGroup_Program.Service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    StudentRepository studentRepository;
    ProgramRepository programRepository;

    public StudentController(StudentService studentService, StudentRepository studentRepository, ProgramRepository programRepository) {
        this.studentService = studentService;
        this.studentRepository = studentRepository;
        this.programRepository = programRepository;

    }


    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody String name, @RequestParam("lastName")String lastName, @RequestParam("gender")String gender) {


        studentService.createStudent();
        Student student = new Student(name,lastName,gender);

        studentRepository.save(student);

        return ResponseEntity.ok(student);
    }



    public ResponseEntity<List<Student>> getListOfStudents(){

        List<Student> studentList =  studentRepository.findAll();

        return ResponseEntity.ok(studentList);
    }


    public ResponseEntity<List<Object[]>> getListOfStudentsAndTheirProgram(){

      List<Object[]> objects = studentRepository.findStudentsAndTheirProgram();



        return ResponseEntity.ok(objects);
    }







}
