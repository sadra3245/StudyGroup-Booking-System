package se.yrgo.studyGroup.Service;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import se.yrgo.studyGroup.Domain.Student;
import se.yrgo.studyGroup.Dto.StudentDto;
import se.yrgo.studyGroup.Repository.ProgramRepository;
import se.yrgo.studyGroup.Repository.StudentRepository;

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


    public Student createStudent(@RequestBody StudentDto dto){

        Student student = new Student(dto.name(),dto.gender());
        log.info("Product Created Successfully");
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
}
