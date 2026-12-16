package se.yrgo.studyGroup.Domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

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
    private Program programName;

    public Student(String name, Gender gender) {
        this.name = name;
        this.gender = gender;
    }


    public Student(){

    }


}
