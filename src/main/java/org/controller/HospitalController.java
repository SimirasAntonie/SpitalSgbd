package org.controller;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import org.models.*;
import java.sql.*;
import java.util.List;

import org.dao.HospitalDAO;

import javafx.fxml.FXML;

import javax.swing.*;

public class HospitalController {

    private ObservableList<Sectie> sectiiData = FXCollections.observableArrayList();
    private ObservableList<Pacient> pacientiData = FXCollections.observableArrayList();

    @FXML
    private TableView<Sectie> tableSectii;

    @FXML
    private TableColumn<Sectie, Integer> id_sectie;
    @FXML
    private TableColumn<Sectie, String> nume_sectie;
    @FXML
    private TableColumn<Sectie, Integer> capacitate_sectie;

    @FXML
    private TableView<Pacient>  tablePacienti;

    @FXML
    private TableColumn<Pacient,Integer> id_pacient;
    @FXML
    private TableColumn<Pacient,String> nume_pacient;
    @FXML
    private TableColumn<Pacient,Integer> varsta_pacient;
    @FXML
    private TableColumn<Pacient,Date> data_internarii_pacienti;
    @FXML
    private TableColumn<Pacient,Integer> id_sectie_pacienti;

    @FXML
    private TextField txtNumeSectie;
    @FXML
    private TextField txtCapacitateSectie;
    @FXML
    private Button btnAdaugareSectie;

    @FXML
    private Button btnStergeSectie;

    HospitalDAO dao= new HospitalDAO("jdbc:postgresql://localhost:5432/Spital", "postgres", "admin");

    @FXML
    public void initialize()
    {

        id_sectie.setCellValueFactory(new PropertyValueFactory<>("id"));
        nume_sectie.setCellValueFactory(new PropertyValueFactory<>("nume"));
        capacitate_sectie.setCellValueFactory(new PropertyValueFactory<>("capacitate"));

        id_pacient.setCellValueFactory(new PropertyValueFactory<>("id"));
        nume_pacient.setCellValueFactory(new PropertyValueFactory<>("nume"));
        varsta_pacient.setCellValueFactory(new PropertyValueFactory<>("varsta"));
        data_internarii_pacienti.setCellValueFactory(new PropertyValueFactory<>("data_internarii"));
        id_sectie_pacienti.setCellValueFactory(new PropertyValueFactory<>("id_sectie"));

        tableSectii.setItems(sectiiData);
        tablePacienti.setItems(pacientiData);


        try{
            List<Sectie> listaSectii = dao.getAllSectie();
            sectiiData.addAll(listaSectii);

            List<Pacient> listaPacienti=dao.getAllPacientiFaraWhere();
            pacientiData.addAll(listaPacienti);

        } catch (SQLException e) {
            System.out.println("Eroare la încărcarea datelor: " + e.getMessage());
        }

    }

    public void handleAdaugaSectie() throws SQLException {
        String numeSectie= txtNumeSectie.getText();
        Integer capacitateSectie= Integer.parseInt(txtCapacitateSectie.getText());
        Sectie s = new Sectie(numeSectie, capacitateSectie);

        try {
            dao.addSectie(s);
            List<Sectie> listaSectie = dao.getAllSectie();
            sectiiData.clear();
            sectiiData.addAll(listaSectie);

        } catch (SQLException e) {
            System.out.println("Eroare la adaugarea datelor: " + e.getMessage());
        }

        txtNumeSectie.clear();
        txtCapacitateSectie.clear();

    }

    public void handleStergeSectie() throws SQLException {
        Sectie sectieSelectata=tableSectii.getSelectionModel().getSelectedItem();
        if(sectieSelectata!=null){
            dao.deleteSectie(sectieSelectata.getId());
            List<Sectie> listaSectie=dao.getAllSectie();
            sectiiData.clear();
            sectiiData.addAll(listaSectie);
        }
    }




}
