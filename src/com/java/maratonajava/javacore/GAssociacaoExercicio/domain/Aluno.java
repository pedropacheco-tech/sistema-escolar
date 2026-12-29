package com.java.maratonajava.javacore.GAssociacaoExercicio.domain;

public class Aluno {
    private String name;
    private int age;
    private Seminarios seminar;

    public Aluno(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Seminarios getSeminar() {
        return seminar;
    }

    public void setSeminar(Seminarios seminar) {
        this.seminar = seminar;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
