package se.yrgo.student.Service;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import se.yrgo.student.Domain.Program;
import se.yrgo.student.Domain.Student;
import se.yrgo.student.Dto.StudentDto;
import se.yrgo.student.Repository.ProgramRepository;
import se.yrgo.student.Repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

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

    public Student getStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student " + id + " finns inte"));
    }


    public Student createStudent( StudentDto dto){
        Student student = new Student(dto.name(),dto.gender());
        log.info("Student Created Successfully");
        return studentRepository.save(student);

    }

    public ResponseEntity<List<Student>> getListOfStudents(){

        List<Student> studentList = studentRepository.findAll();
        return ResponseEntity.ok(studentList);
    }

    public ResponseEntity<List<Object[]>> getListOfStudentsAndTheirProgram(){
        List<Object[]> objects = studentRepository.findStudentsAndTheirProgram();
        return ResponseEntity.ok(objects);

    }

    public Student assignProgram(Long studentId, Long programId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student " + studentId + " finns inte"));

        Program program = programRepository.findById(programId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Program " + programId + " finns inte"));

        student.setProgram(program);
        return studentRepository.save(student);
    }



}
