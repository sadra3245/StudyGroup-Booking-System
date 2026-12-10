package Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import main.java.se.yrgo.studyGroup.Dto.ProgramDto;
import main.java.se.yrgo.studyGroup.Service.ProgramService;

import java.util.List;

@Controller
@RequestMapping("/programs")
public class ProgramController {

    ProgramService programService;

    public ProgramController(ProgramService programService) {
        this.programService = programService;
    }


    @PostMapping
    public String createProgram(@RequestBody() ProgramDto name) {
        programService.createProgram(name);
        return "redirect:programs";
    }

    @GetMapping("")
    public String showPrograms(Model model){
        model.addAttribute("programs",programService.getListOfPrograms());
        return "programs";
    }



    @RequestMapping("program-and-students")
    public ResponseEntity<List<Object[]>> getListOfProgramsAndTheirStudents(){
        return ResponseEntity.ok(programService.getListOfProgramsAndTheirStudents());
    }

}
