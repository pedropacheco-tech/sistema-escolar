package com.java.maratonajava.javacore.GAssociacaoExercicio.domain;

import java.util.ArrayList;
import java.util.List;

public class Local {
    private String address;
    private List<Seminarios> seminars = new ArrayList<>();

    public Local(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Seminarios> getSeminars() {
        return seminars;
    }

    public void setSeminars(Seminarios seminar) {
        this.seminars.add(seminar);
    }
}
