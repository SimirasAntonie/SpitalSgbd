package org.models;

public class Sectie {
    private int id;
    private String nume;
    private int capacitate;

    public Sectie(int id, String nume, int capacitate) {
        this.id = id;
        this.nume = nume;
        this.capacitate = capacitate;
    }

    public Sectie(String nume, int capacitate) {
        this.nume = nume;
        this.capacitate = capacitate;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNume() {
        return nume;
    }
    public void setNume(String nume) {
        this.nume = nume;
    }
    public int getCapacitate() {
        return capacitate;
    }
    public void setCapacitate(int capacitate) {
        this.capacitate = capacitate;
    }
    @Override
    public String toString() {
        return "id:" + id + "nume:" + nume + "capacitate:" + capacitate;
    }
}
