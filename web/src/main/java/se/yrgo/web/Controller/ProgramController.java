package se.yrgo.web.Controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import se.yrgo.web.View.NewProgramRequest;
import se.yrgo.web.client.Student_ProgramApiClient;

import java.util.List;

@Controller
@RequestMapping("/programs")
public class ProgramController {

    private final Student_ProgramApiClient api;
    
    public ProgramController(Student_ProgramApiClient api) {
        this.api = api;
    }

    @GetMapping("")
    public String showPrograms(Model model) {
        model.addAttribute("programs", api.getPrograms());
        model.addAttribute("students", api.getStudents());
        return "programs";
    }

    @PostMapping("")
    public String createProgram(@RequestParam String programName) {
        api.createProgram(new NewProgramRequest(programName));
        return "redirect:/programs";
    }

    @PostMapping("/enroll")
    public String enrollStudent(@RequestParam Long studentId, @RequestParam Long programId) {
        api.assignProgram(studentId, programId);
        return "redirect:/programs";
    }



}

