package se.yrgo.studyGroup.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import se.yrgo.studyGroup.Domain.Program;
import se.yrgo.studyGroup.Domain.Student;
import se.yrgo.studyGroup.Dto.ProgramDto;
import se.yrgo.studyGroup.Repository.ProgramRepository;
import se.yrgo.studyGroup.Repository.StudentRepository;
import se.yrgo.studyGroup.Service.ProgramService;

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



    @RequestMapping("program-and-students")
    public ResponseEntity<List<Object[]>> getListOfProgramsAndTheirStudents(){
        return ResponseEntity.ok(programService.getListOfProgramsAndTheirStudents());
    }

}
