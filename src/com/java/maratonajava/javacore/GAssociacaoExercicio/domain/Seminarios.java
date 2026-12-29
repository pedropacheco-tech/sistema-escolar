package com.java.maratonajava.javacore.GAssociacaoExercicio.domain;

import java.util.ArrayList;
import java.util.List;

public class Seminarios {
    private String title;
    private List<Aluno> students = new ArrayList<>();
    private Local local;
    private Professor professor;

    public Seminarios(String title, Local local) {
        this.title = title;
        this.local = local;
    }

    public List<Aluno> getStudents() {
        return students;
    }

    public void setStudents(Aluno student) {
        this.students.add(student);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Local getLocal() {
        return local;
    }

    public void setLocal(Local local) {
        this.local = local;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }
}
