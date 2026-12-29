package com.java.maratonajava.javacore.GAssociacaoExercicio.domain;

import java.util.ArrayList;
import java.util.List;

public class Professor {
    private String name;
    private String speciality;
    private List<Seminarios> seminars =  new ArrayList<>();

    public Professor(String name, String speciality) {
        this.name = name;
        this.speciality = speciality;
    }

    public List<Seminarios> getSeminars() {
        return seminars;
    }

    public void setSeminars(Seminarios seminar) {
        this.seminars.add(seminar);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpeciality() {
        return speciality;
    }

    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }
}
