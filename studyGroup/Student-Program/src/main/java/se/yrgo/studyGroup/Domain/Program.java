package se.yrgo.studyGroup.Domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Entity
public class Program {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    private String programName;
    @OneToMany(mappedBy = "programName")
    @JsonIgnore
    List<Student> studentList = new ArrayList<>();


    public Program(String programName) {
        this.programName = programName;
    }

    public Program() {

    }

}
