package se.yrgo.web.View;

import java.util.List;

public record ProgramView(Long id, String programName, List<StudentView> studentList) {
}
