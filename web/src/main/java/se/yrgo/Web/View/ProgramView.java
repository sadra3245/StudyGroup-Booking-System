package se.yrgo.studyGroup.Web.View;

import java.util.List;

public record ProgramView(Long id, String programName, List<StudentView> studentList) {
}
