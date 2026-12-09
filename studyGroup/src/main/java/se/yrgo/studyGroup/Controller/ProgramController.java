package se.yrgo.studyGroup.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import se.yrgo.studyGroup.Domain.Program;
import se.yrgo.studyGroup.Domain.Student;
import se.yrgo.studyGroup.Dto.ProgramDto;
import se.yrgo.studyGroup.Repository.ProgramRepository;
import se.yrgo.studyGroup.Repository.StudentRepository;
import se.yrgo.studyGroup.Service.ProgramService;

import java.util.List;

@RestController
@RequestMapping("/program")
@CrossOrigin(origins = "http://localhost:5173")
public class ProgramController {

    ProgramRepository programRepository;
    StudentRepository studentRepository;
    ProgramService programService;

    public ProgramController(ProgramRepository programRepository, StudentRepository studentRepository, ProgramService programService) {
        this.programRepository = programRepository;
        this.studentRepository = studentRepository;
        this.programService = programService;
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Program> createProgram(@RequestBody() ProgramDto name) {
        return ResponseEntity.ok(programService.createProduct(name));
    }


    @GetMapping("")
    public List<Program> getListOfPrograms(){
        return programService.getListOfPrograms();
    }

    @RequestMapping("program-and-students")
    public ResponseEntity<List<Object[]>> getListOfProgramsAndTheirStudents(){
        return ResponseEntity.ok(programService.getListOfProgramsAndTheirStudents());
    }

}
