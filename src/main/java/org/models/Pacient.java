package org.models;

import jakarta.persistence.*;

import java.sql.Date;

@Entity
@Table(name = "Pacienti")
public class Pacient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "nume", nullable = false)
    private String nume;

    @Column(name = "varsta")
    private int varsta;

    @Column(name = "data_internarii")
    private Date data_internarii;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_sectie", nullable = false)
    private Sectie sectie;

    public Pacient() {
    }

    public Pacient(String nume, int varsta, Date data_internarii, Sectie sectie) {
        this.nume = nume;
        this.varsta = varsta;
        this.data_internarii = data_internarii;
        this.sectie = sectie;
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

    public int getVarsta() {
        return varsta;
    }

    public void setVarsta(int varsta) {
        this.varsta = varsta;
    }

    public Date getData_internarii() {
        return data_internarii;
    }

    public void setData_internarii(Date data_internarii) {
        this.data_internarii = data_internarii;
    }

    public Sectie getSectie() {
        return sectie;
    }

    public void setSectie(Sectie sectie) {
        this.sectie = sectie;
    }
}