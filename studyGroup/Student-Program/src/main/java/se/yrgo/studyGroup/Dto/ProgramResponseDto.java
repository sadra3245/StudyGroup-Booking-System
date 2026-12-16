package se.yrgo.studyGroup.Dto;

import java.util.List;

public record ProgramResponseDto(String programName, List<StudentDto> studentList) {
}
