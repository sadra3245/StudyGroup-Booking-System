package se.yrgo.student.Domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Enumerated(EnumType.STRING)
    private Gender gender;
    @ManyToOne
    @JoinColumn(name = "program_id")
    @JsonIgnore
    private Program program;

    public Student(String name, Gender gender) {
        this.name = name;
        this.gender = gender;
    }


    public Student(){

    }


}
