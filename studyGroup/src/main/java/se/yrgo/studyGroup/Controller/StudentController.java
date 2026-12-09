package se.yrgo.studyGroup.Controller;

import org.apache.coyote.Response;
import org.bouncycastle.math.raw.Mod;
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

@Controller
@RequestMapping("/student")
public class StudentController {

    StudentRepository studentRepository;
    ProgramRepository programRepository;
    StudentService studentService;
    public StudentController(StudentRepository studentRepository, ProgramRepository programRepository, StudentService studentService) {
        this.studentRepository = studentRepository;
        this.programRepository = programRepository;
        this.studentService = studentService;
    }

    @PostMapping("")
    @ResponseStatus(HttpStatus.CREATED)
    public String createStudent(@ModelAttribute StudentDto dto) {

        studentService.createStudent(dto);

        return "redirect:student";
    }



    @RequestMapping("/all-students")
    public String getListOfStudents(Model model){
        model.addAttribute("students",studentService.getListOfStudents().getBody());
        model.addAttribute("genders", Gender.values());
        return "all-students";
    }

    @RequestMapping("students-and-programs")
    public ResponseEntity<List<Object[]>> getListOfStudentsAndTheirProgram(){
        return ResponseEntity.ok(studentService.getListOfStudentsAndTheirProgram().getBody());
    }







}
