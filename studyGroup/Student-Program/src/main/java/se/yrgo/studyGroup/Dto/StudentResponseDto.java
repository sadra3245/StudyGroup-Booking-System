package se.yrgo.studyGroup.Dto;

import se.yrgo.studyGroup.Domain.Gender;
import se.yrgo.studyGroup.Domain.Program;

public record StudentResponseDto(Long id, String name, Gender gender, ProgramDto programView) {
}
