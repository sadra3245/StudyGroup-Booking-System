package se.yrgo.student.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import se.yrgo.student.Domain.Program;
import se.yrgo.student.Domain.Student;
import se.yrgo.student.Dto.ProgramDto;
import se.yrgo.student.Repository.ProgramRepository;
import se.yrgo.student.Repository.StudentRepository;
import se.yrgo.student.Service.ProgramService;

import java.util.List;

@RestController
@RequestMapping("/programs")
public class ProgramController {

    ProgramService programService;

    public ProgramController(ProgramService programService) {
        this.programService = programService;
    }


    @PostMapping
    public ResponseEntity<Program> createProgram(@RequestBody() ProgramDto name) {
        return ResponseEntity.status(HttpStatus.CREATED).body(programService.createProgram(name));


    }

    @GetMapping("")
    public ResponseEntity<List<Program>> showPrograms(){

        return ResponseEntity.ok(programService.getListOfPrograms());
    }



    @RequestMapping("programs")
    public ResponseEntity<List<Object[]>> getListOfProgramsAndTheirStudents(){
        return ResponseEntity.ok(programService.getListOfProgramsAndTheirStudents());
    }

}
