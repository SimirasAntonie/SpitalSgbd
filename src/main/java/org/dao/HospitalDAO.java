package org.dao;
import org.models.Sectie;
import org.models.Pacient;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class HospitalDAO {
    private String url;
    private String user;
    private String password;

    public HospitalDAO(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    public List<Sectie> getAllSectie() throws SQLException {
        List<Sectie> sectii = new ArrayList<>();
        String sql="select * from Sectii";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)){
            while (rs.next()) {
                int id=rs.getInt("id");
                String nume=rs.getString("nume");
                int capacitate=rs.getInt("capacitate");

                Sectie s = new Sectie(id,nume,capacitate);

                sectii.add(s);
            }
        }
        return sectii;
    }

    public void addSectie(Sectie s) throws SQLException {
        String nume = s.getNume();
        int capacitate = s.getCapacitate();
        try (Connection con = DriverManager.getConnection(url, user, password); PreparedStatement stmt = con.prepareStatement("insert into Sectii(nume, capacitate) values(?,?)")){
            stmt.setString(1, nume);
            stmt.setInt(2, capacitate);
            stmt.executeUpdate();
    }
    }

    public void deleteSectie(int idSectie) throws SQLException {
        int id=idSectie;
        String sql="delete from Sectii where id=?";
        try (Connection con = DriverManager.getConnection(url, user, password); PreparedStatement stmt = con.prepareStatement(sql)){
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }

    }

    public List<Pacient> getAllPacient(int idSectie) throws SQLException {
        List<Pacient> pacienti = new ArrayList<>();
        String sql="select * from Pacienti where id_sectie= ?";
        try (Connection con = DriverManager.getConnection(url, user, password);
        PreparedStatement stmt = con.prepareStatement(sql);
        ){
            stmt.setInt(1,idSectie);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String nume = rs.getString("nume");
                    int varsta = rs.getInt("varsta");
                    Date data_internarii = rs.getDate("data_internarii");

                    Pacient p = new Pacient(id, nume, varsta, data_internarii, idSectie);

                    pacienti.add(p);
                }
            }
        }
        return pacienti;
    }

    public List<Pacient> getAllPacientiFaraWhere() throws SQLException {
        List<Pacient> pacienti = new ArrayList<>();
        String sql="select * from Pacienti";
        try (Connection con = DriverManager.getConnection(url, user, password); Statement stmt = con.createStatement(); ResultSet rs = stmt.executeQuery(sql)){
            while (rs.next()) {
                int id = rs.getInt("id");
                String nume = rs.getString("nume");
                int varsta = rs.getInt("varsta");
                Date data_internarii = rs.getDate("data_internarii");
                int id_sectie = rs.getInt("id_sectie");

                Pacient p = new Pacient(id, nume, varsta, data_internarii, id_sectie);

                pacienti.add(p);
            }


        }
        return pacienti;
    }

    public void addPacient(Pacient p) throws SQLException {
        String nume = p.getNume();
        int varsta = p.getVarsta();
        Date data_internarii = p.getData_internarii();
        int id_sectie = p.getId_sectie();

        String sql = "INSERT INTO Pacienti(nume,varsta,data_internarii,id_sectie) VALUES (?,?,?,?)";
        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = con.prepareStatement(sql);)
        {
            stmt.setString(1,nume);
            stmt.setInt(2,varsta);
            stmt.setDate(3,data_internarii);
            stmt.setInt(4,id_sectie);

            stmt.executeUpdate();

        }
    }

    public void updatePacient(Pacient p) throws SQLException {
        int id=p.getId();
        String nume = p.getNume();
        int varsta = p.getVarsta();
        Date data_internarii = p.getData_internarii();
        int id_sectie = p.getId_sectie();

        String sql="UPDATE Pacienti SET nume=?,varsta=?, data_internarii=? WHERE id=?";
        try (Connection con = DriverManager.getConnection(url, user, password);
        PreparedStatement stmt = con.prepareStatement(sql);)
        {
            stmt.setString(1,nume);
            stmt.setInt(2,varsta);
            stmt.setDate(3,data_internarii);
            stmt.setInt(4,id);
            stmt.executeUpdate();

        }
    }

    public void deletePacient(int idPacient) throws SQLException {
        int id=idPacient;
        String sql="delete from Pacienti where id= ?";

        try (Connection con = DriverManager.getConnection(url, user, password);
        PreparedStatement stmt = con.prepareStatement(sql);){
            stmt.setInt(1,id);
            stmt.executeUpdate();

        }
    }
}

