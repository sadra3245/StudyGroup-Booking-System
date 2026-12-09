package se.yrgo.studyGroup.Service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import se.yrgo.studyGroup.Domain.Program;
import se.yrgo.studyGroup.Dto.ProgramDto;
import se.yrgo.studyGroup.Repository.ProgramRepository;

import java.util.List;

@Service
@Slf4j
public class ProgramService {

    private final ProgramRepository programRepository;

    public ProgramService(ProgramRepository repository) {
        this.programRepository = repository;
    }

    public Program createProduct(ProgramDto dto){

        Program  program = new Program(dto.programName());
        programRepository.save(program);
        log.info("Product Created Sucessfully");
        return program;

    }


    public List<Program> getListOfPrograms(){

        return programRepository.findAll();
    }

    public List<Object[]>  getListOfProgramsAndTheirStudents(){

        return programRepository.findProgramsAndTheirStudents();
    }



}
