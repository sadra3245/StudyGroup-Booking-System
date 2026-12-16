package se.yrgo.studyGroup.Domain;


import lombok.Getter;

@Getter
public enum Gender {
    Female ("Female"),
    Male ("Male"),
    NonBinary  ("NonBinary"),
    Unspecified ( "Unspecified");

    private final String label;

    Gender(String label) {
        this.label = label;
    }

}
