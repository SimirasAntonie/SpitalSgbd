package org.controller;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.models.*;
import java.sql.*;
import java.util.List;

import org.dao.HospitalDAO;

import javafx.fxml.FXML;

import javax.swing.*;

public class HospitalController {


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
    private TextField txtNumePacient;
    @FXML
    private TextField txtVarstaPacient;
    @FXML
    private TextField txtDataInternariiPacient;


    @FXML
    private Button btnStergeSectie;
    @FXML
    private Button btnAdaugaPacient;
    @FXML
    private Button btnStergePacient;
    @FXML
    private Button btnModificaPacient;


    private int selectedSectieId = -1;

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


        tableSectii.getSelectionModel().selectedItemProperty().addListener((observable, vecheaSectie, nouaSectie) -> {
            if(nouaSectie!=null) {
                clearPacienti();
                selectedSectieId=nouaSectie.getId();
                incarcaPacienti(selectedSectieId);
            }
            });

        incarcaSectii();

        tablePacienti.getSelectionModel().selectedItemProperty().addListener((observable, vechiPacient, nouPacient) -> {
            if(nouPacient!=null) {
                txtNumePacient.setText(nouPacient.getNume());
                txtVarstaPacient.setText(String.valueOf(nouPacient.getVarsta()));
                txtDataInternariiPacient.setText(String.valueOf(nouPacient.getData_internarii()));
            }
        });

    }

    private void incarcaPacienti(int idSectie) {
        try {
            ObservableList<Pacient> pacientData = FXCollections.observableArrayList(dao.getAllPacient(idSectie));
            tablePacienti.setItems(pacientData);
        } catch (SQLException e) {
            showAlert("Eroare","Eroare la afisare pacienti: " + e.getMessage());
        }
    }


    public void incarcaSectii() {
        try {
            ObservableList<Sectie> sectiiData = FXCollections.observableArrayList(dao.getAllSectie());
            tableSectii.setItems(sectiiData);

        } catch (SQLException e) {
            showAlert("Eroare","Eroare la afisare sectii: " + e.getMessage());
        }
    }

    public void handleAdaugaPacient() {
        Pacient p = new Pacient(txtNumePacient.getText(), Integer.parseInt(txtVarstaPacient.getText()), Date.valueOf(txtDataInternariiPacient.getText()), selectedSectieId);
        try {
            dao.addPacient(p);
            incarcaPacienti(selectedSectieId);
            clearPacienti();
        } catch (SQLException e) {
            showAlert("Eroare","Eroare la adaugare pacient: " + e.getMessage());
        }

    }

    public void handleStergePacient() {
        Pacient p = tablePacienti.getSelectionModel().getSelectedItem();
        try{
            dao.deletePacient(p.getId());
            incarcaPacienti(selectedSectieId);
            clearPacienti();
        } catch (SQLException e) {
            showAlert("Eroare","Eroare la stergere pacient" + e.getMessage());
        }
    }

    public void handleModificaPacient() {
        Pacient selectat = tablePacienti.getSelectionModel().getSelectedItem();
        try{
            Pacient p = new Pacient(selectat.getId(),txtNumePacient.getText(), Integer.parseInt(txtVarstaPacient.getText()), Date.valueOf(txtDataInternariiPacient.getText()), selectedSectieId);
            dao.updatePacient(p);
            incarcaPacienti(selectedSectieId);
            clearPacienti();
        } catch (SQLException e) {
            showAlert("Eroare", "Eroare la modifica pacient: " + e.getMessage());
        }
    }


    private void clearPacienti() {
        txtNumePacient.clear();
        txtVarstaPacient.clear();
        txtDataInternariiPacient.clear();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
