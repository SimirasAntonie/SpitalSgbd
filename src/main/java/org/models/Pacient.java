package org.models;
import java.sql.Date;

public class Pacient {
    private int id;
    private String nume;
    private int varsta;
    private Date data_internarii;
    private int id_sectie;

    public Pacient(int id, String nume, int varsta, Date data_internarii, int id_sectie ) {
        this.id = id;
        this.nume = nume;
        this.varsta = varsta;
        this.data_internarii = data_internarii;
        this.id_sectie = id_sectie;
    }

    public Pacient(String nume, int varsta, Date data_internarii, int id_sectie) {
        this.nume = nume;
        this.varsta = varsta;
        this.data_internarii = data_internarii;
        this.id_sectie = id_sectie;
    }

    public void setId_sectie(int id_sectie) {
        this.id_sectie = id_sectie;
    }

    public void setData_internarii(Date data_internarii) {
        this.data_internarii = data_internarii;
    }

    public void setVarsta(int varsta) {
        this.varsta = varsta;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_sectie() {
        return id_sectie;
    }

    public Date getData_internarii() {
        return data_internarii;
    }

    public int getVarsta() {
        return varsta;
    }

    public String getNume() {
        return nume;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Pacient{" +
                "id=" + id +
                ", nume='" + nume + '\'' +
                ", varsta=" + varsta +
                ", data_internarii=" + data_internarii +
                ", id_sectie=" + id_sectie +
                '}';
    }

}
