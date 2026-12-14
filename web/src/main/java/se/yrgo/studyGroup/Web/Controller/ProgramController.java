package se.yrgo.studyGroup.Web.Controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import se.yrgo.studyGroup.Web.View.NewProgramRequest;
import se.yrgo.studyGroup.Web.client.Student_ProgramApiClient;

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
        return "programs";
    }

    @PostMapping("")
    public String createProgram(@RequestParam String programName) {
        api.createProgram(new NewProgramRequest(programName));
        return "redirect:/programs";
    }
}