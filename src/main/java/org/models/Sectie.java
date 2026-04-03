package org.models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Sectii")
public class Sectie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "nume", nullable = false)
    private String nume;

    @Column(name = "capacitate")
    private int capacitate;

    @OneToMany(mappedBy = "sectie", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Pacient> pacienti = new ArrayList<>();

    public Sectie() {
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

    public List<Pacient> getPacienti() {
        return pacienti;
    }

    public void setPacienti(List<Pacient> pacienti) {
        this.pacienti = pacienti;
    }
}