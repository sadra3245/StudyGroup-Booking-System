package se.yrgo.web.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import se.yrgo.web.View.NewStudentRequest;
import se.yrgo.web.client.Student_ProgramApiClient;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentPageController {

    private final Student_ProgramApiClient students;


    public StudentPageController(Student_ProgramApiClient students) {
        this.students = students;
    }

    @GetMapping()
    public String showStudents(Model model) {
        model.addAttribute("students", students.getStudents());
        model.addAttribute("genders", List.of("Male", "Female", "NonBinary", "Unspecified"));
        return "students";
    }

    @PostMapping()
    public String addStudent(@RequestParam String name, @RequestParam String gender) {
        students.create(new NewStudentRequest(name, gender));
        return "redirect:/students";
    }


}