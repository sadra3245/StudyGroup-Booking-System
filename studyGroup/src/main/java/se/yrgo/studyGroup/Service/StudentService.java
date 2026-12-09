package se.yrgo.studyGroup.Service;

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
public class StudentService {

  private final   StudentRepository studentRepository;
  private final ProgramRepository programRepository;

    public StudentService(StudentRepository studentRepository, ProgramRepository programRepository) {
        this.studentRepository = studentRepository;
        this.programRepository = programRepository;
    }


    public ResponseEntity<Student> createStudent(@RequestBody StudentDto dto){

        Student student = new Student(dto.name(),dto.gender());

        studentRepository.save(student);

        return ResponseEntity.ok(student);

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
