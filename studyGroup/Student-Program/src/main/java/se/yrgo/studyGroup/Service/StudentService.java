package se.yrgo.studyGroup.Service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import se.yrgo.studyGroup.Domain.Program;
import se.yrgo.studyGroup.Domain.Student;
import se.yrgo.studyGroup.Dto.ProgramDto;
import se.yrgo.studyGroup.Dto.StudentDto;
import se.yrgo.studyGroup.Dto.StudentResponseDto;
import se.yrgo.studyGroup.Repository.ProgramRepository;
import se.yrgo.studyGroup.Repository.StudentRepository;

import java.util.ArrayList;
import java.util.List;
@Service
@Slf4j
@Transactional
public class StudentService {

  private final   StudentRepository studentRepository;
  private final ProgramRepository programRepository;

    public StudentService(StudentRepository studentRepository, ProgramRepository programRepository) {
        this.studentRepository = studentRepository;
        this.programRepository = programRepository;
    }


    public Student createStudent(StudentDto dto) {
        log.info("Creating student from dto: name={}, gender={}", dto.name(), dto.gender());
        Student student = new Student(dto.name(), dto.gender());
        Student saved = studentRepository.save(student);
        log.info("Saved student: id={}, name={}, gender={}", saved.getId(), saved.getName(), saved.getGender());
        return saved;
    }

    public ResponseEntity<List<StudentResponseDto>> getListOfStudents() {
        List<StudentResponseDto> list = new ArrayList<>();
        for (Student s : studentRepository.findAll()) {
            ProgramDto p = s.getProgramName() == null
                    ? null
                    : new ProgramDto(s.getProgramName().getProgramName());
            list.add(new StudentResponseDto(s.getId(), s.getName(), s.getGender(), p));
        }
        return ResponseEntity.ok(list);
    }
    public void assignProgram(Long id,Long proid){

        Student stu = studentRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);

        Program pro = programRepository.findById(proid)
                .orElseThrow(EntityNotFoundException::new);

        stu.setProgramName(pro);

    }

}
