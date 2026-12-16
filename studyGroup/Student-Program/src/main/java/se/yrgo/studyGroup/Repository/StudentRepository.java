package se.yrgo.studyGroup.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import se.yrgo.studyGroup.Domain.Student;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query("SELECT s.name,s.programName from Student as s left join Program as p")
    List<Object[]> findStudentsAndTheirProgram();
}
