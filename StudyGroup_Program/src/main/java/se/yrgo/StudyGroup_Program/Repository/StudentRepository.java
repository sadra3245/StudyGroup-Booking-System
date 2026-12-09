package se.yrgo.StudyGroup_Program.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import se.yrgo.StudyGroup_Program.Domain.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findbyname(String name);

    @Query("SELECT s.name,s.program,s.class  from Student as s left join Program as p")
    List<Object[]> findStudentsAndTheirProgram();
}
