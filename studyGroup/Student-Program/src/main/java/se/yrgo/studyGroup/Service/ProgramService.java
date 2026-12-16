package se.yrgo.studyGroup.Service;

import jakarta.transaction.TransactionScoped;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import se.yrgo.studyGroup.Domain.Student;
import se.yrgo.studyGroup.Dto.ProgramResponseDto;
import se.yrgo.studyGroup.Dto.StudentDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import se.yrgo.studyGroup.Domain.Program;
import se.yrgo.studyGroup.Dto.ProgramDto;
import se.yrgo.studyGroup.Repository.ProgramRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@Transactional
public class ProgramService {

    private final ProgramRepository programRepository;

    public ProgramService(ProgramRepository repository) {
        this.programRepository = repository;
    }

    public Program createProgram(ProgramDto dto){

        Program  program = new Program(dto.programName());
       Program saved = programRepository.save(program);
        log.info("Product Created Successfully");
        return saved;

    }


    public List<ProgramResponseDto> getListOfPrograms() {
        List<ProgramResponseDto> result = new ArrayList<>();

        for (Program program : programRepository.findAll()) {
            List<StudentDto> students = new ArrayList<>();
            if (program.getStudentList() != null) {
                for (Student student : program.getStudentList()) {
                    students.add(new StudentDto(student.getName(), student.getGender()));
                }
            }
            result.add(new ProgramResponseDto(program.getProgramName(), students));
        }

        return result;
    }

    public List<Object[]>  getListOfProgramsAndTheirStudents(){

        return programRepository.findProgramsAndTheirStudents();
    }



}
