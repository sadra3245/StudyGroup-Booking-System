package Controller;

import View.NewStudentRequest;
import client.Student_ProgramApiClient;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class StudentPageController {

    private final Student_ProgramApiClient students;

    public StudentPageController(Student_ProgramApiClient students) {
        this.students = students;
    }

    @GetMapping("/students")
    public String showStudents(Model model) {
        model.addAttribute("students", students.getall());
        model.addAttribute("genders", List.of("MALE", "FEMALE","NON-BINARY","UNSPECIFIED"));
        return "students";
    }

    @PostMapping("/students")
    public String addStudent(@RequestParam String name, @RequestParam String gender) {
        students.create(new NewStudentRequest(name, gender));
        return "redirect:/students";
    }
}