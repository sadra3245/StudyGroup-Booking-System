package se.yrgo.StudyGroup_Program.Service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import se.yrgo.StudyGroup_Program.Domain.Student;
import se.yrgo.StudyGroup_Program.Dto.StudentDto;
import se.yrgo.StudyGroup_Program.Repository.ProgramRepository;
import se.yrgo.StudyGroup_Program.Repository.StudentRepository;

@Service
public class StudentService {

    private StudentRepository studentRepository;
    private ProgramRepository programRepository;

    public StudentService(StudentRepository studentRepository, ProgramRepository programRepository) {
        this.studentRepository = studentRepository;
        this.programRepository = programRepository;
    }

    @Transactional
    public Student createStudent(StudentDto studentDto){

        Student student = new Student(studentDto.name(),studentDto.lastName(),studentDto.gender());


        return studentRepository.save(student);
    }


}
