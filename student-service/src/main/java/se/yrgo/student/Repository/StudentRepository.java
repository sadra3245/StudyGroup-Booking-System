package se.yrgo.student.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import se.yrgo.student.Domain.Student;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query("SELECT s.name,s.program from Student as s left join Program as p")
    List<Object[]> findStudentsAndTheirProgram();
}
