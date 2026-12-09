package se.yrgo.StudyGroup_Program.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import se.yrgo.StudyGroup_Program.Domain.Program;

import java.util.List;
import java.util.Optional;

public interface ProgramRepository extends JpaRepository<Program ,Long> {

    Optional<Program> findByProgramName(String programName);

    @Query("SELECT p.programName, s.name, p.studentList  FROM Program as p left join p.studentList s")
   List<Object[]> findProgramsAndTheirStudents();
}
