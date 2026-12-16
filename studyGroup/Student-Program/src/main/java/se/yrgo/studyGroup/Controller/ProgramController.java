package se.yrgo.studyGroup.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.yrgo.studyGroup.Domain.Program;
import se.yrgo.studyGroup.Dto.ProgramDto;
import se.yrgo.studyGroup.Dto.ProgramResponseDto;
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
    public ResponseEntity<List<ProgramResponseDto>> showPrograms(){

        return ResponseEntity.ok(programService.getListOfPrograms());
    }



    @RequestMapping("programs")
    public ResponseEntity<List<Object[]>> getListOfProgramsAndTheirStudents(){
        return ResponseEntity.ok(programService.getListOfProgramsAndTheirStudents());
    }

}
