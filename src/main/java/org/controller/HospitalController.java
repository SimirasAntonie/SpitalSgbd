package org.controller;

import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.dao.HospitalDAO;
import org.models.Pacient;
import org.models.Sectie;

import java.sql.Date;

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
    private TableView<Pacient> tablePacienti;

    @FXML
    private TableColumn<Pacient, Integer> id_pacient;
    @FXML
    private TableColumn<Pacient, String> nume_pacient;
    @FXML
    private TableColumn<Pacient, Integer> varsta_pacient;
    @FXML
    private TableColumn<Pacient, Date> data_internarii_pacienti;
    @FXML
    private TableColumn<Pacient, Integer> id_sectie_pacienti;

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

    private HospitalDAO dao = new HospitalDAO();

    @FXML
    public void initialize() {

        id_sectie.setCellValueFactory(new PropertyValueFactory<>("id"));
        nume_sectie.setCellValueFactory(new PropertyValueFactory<>("nume"));
        capacitate_sectie.setCellValueFactory(new PropertyValueFactory<>("capacitate"));

        id_pacient.setCellValueFactory(new PropertyValueFactory<>("id"));
        nume_pacient.setCellValueFactory(new PropertyValueFactory<>("nume"));
        varsta_pacient.setCellValueFactory(new PropertyValueFactory<>("varsta"));
        data_internarii_pacienti.setCellValueFactory(new PropertyValueFactory<>("data_internarii"));

        id_sectie_pacienti.setCellValueFactory(cellData -> {
            if (cellData.getValue().getSectie() != null) {
                return new SimpleObjectProperty<>(cellData.getValue().getSectie().getId());
            }
            return null;
        });

        tableSectii.getSelectionModel().selectedItemProperty().addListener((observable, vecheaSectie, nouaSectie) -> {
            if (nouaSectie != null) {
                clearPacienti();
                selectedSectieId = nouaSectie.getId();
                incarcaPacienti(selectedSectieId);
            }
        });

        incarcaSectii();

        tablePacienti.getSelectionModel().selectedItemProperty().addListener((observable, vechiPacient, nouPacient) -> {
            if (nouPacient != null) {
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
        } catch (Exception e) {
            showAlert("Eroare", "Eroare la afișare pacienți: " + e.getMessage());
        }
    }

    public void incarcaSectii() {
        try {
            ObservableList<Sectie> sectiiData = FXCollections.observableArrayList(dao.getAllSectie());
            tableSectii.setItems(sectiiData);

        } catch (Exception e) {
            showAlert("Eroare", "Eroare la afișare secții: " + e.getMessage());
        }
    }

    @FXML
    public void handleAdaugaPacient() {
        if (selectedSectieId <= 0) {
            showAlert("Eroare Validare", "Te rog să selectezi o secție din tabelul de sus pentru a adăuga pacientul!");
            return;
        }

        String nume = txtNumePacient.getText().trim();
        String varstaText = txtVarstaPacient.getText().trim();
        String dataText = txtDataInternariiPacient.getText().trim();

        if (nume.isEmpty() || varstaText.isEmpty() || dataText.isEmpty()) {
            showAlert("Eroare Validare", "Toate câmpurile (Nume, Vârstă, Data) sunt obligatorii!");
            return;
        }

        try {
            int varsta = Integer.parseInt(varstaText);
            Date dataInternarii = Date.valueOf(dataText);


            Sectie sectieSelectata = new Sectie();
            sectieSelectata.setId(selectedSectieId);

            Pacient p = new Pacient(nume, varsta, dataInternarii, sectieSelectata);

            dao.addPacient(p);
            incarcaPacienti(selectedSectieId);
            clearPacienti();

        } catch (NumberFormatException e) {
            showAlert("Eroare Validare", "Vârsta trebuie să fie un număr valid (ex: 45)!");

        } catch (IllegalArgumentException e) {
            showAlert("Eroare Validare", "Data internării trebuie să respecte formatul An-Lună-Zi (ex: 2024-10-25)!");

        } catch (Exception e) {
            showAlert("Eroare Bază de Date", "Eroare la adăugarea pacientului: " + e.getMessage());
        }
    }

    @FXML
    private void handleStergePacient() {
        Pacient pacientSelectat = tablePacienti.getSelectionModel().getSelectedItem();
        if (pacientSelectat == null) {
            showAlert("Eroare Validare", "Te rog să selectezi un pacient din tabel pentru a-l șterge!");
            return;
        }

        try {
            dao.deletePacient(pacientSelectat.getId());
            incarcaPacienti(pacientSelectat.getSectie().getId());
            clearPacienti();

        } catch (Exception e) {
            showAlert("Eroare Bază de Date", "Nu am putut șterge pacientul: " + e.getMessage());
        }
    }

    @FXML
    public void handleModificaPacient() {
        Pacient pacientSelectat = tablePacienti.getSelectionModel().getSelectedItem();
        if (pacientSelectat == null) {
            showAlert("Eroare Validare", "Te rog să selectezi un pacient din tabel pentru a-l modifica!");
            return;
        }

        String nume = txtNumePacient.getText().trim();
        String varstaText = txtVarstaPacient.getText().trim();
        String dataText = txtDataInternariiPacient.getText().trim();

        if (nume.isEmpty() || varstaText.isEmpty() || dataText.isEmpty()) {
            showAlert("Eroare Validare", "Toate câmpurile (Nume, Vârstă, Data) sunt obligatorii pentru modificare!");
            return;
        }

        try {
            int varsta = Integer.parseInt(varstaText);
            Date dataInternarii = Date.valueOf(dataText);

            Sectie sectieSelectata = new Sectie();
            sectieSelectata.setId(selectedSectieId);

            Pacient p = new Pacient(nume, varsta, dataInternarii, sectieSelectata);
            p.setId(pacientSelectat.getId());

            dao.updatePacient(p);
            incarcaPacienti(selectedSectieId);

            clearPacienti();

        } catch (NumberFormatException e) {
            showAlert("Eroare Validare", "Vârsta trebuie să fie un număr valid (ex: 45)!");

        } catch (IllegalArgumentException e) {
            showAlert("Eroare Validare", "Data internării trebuie să respecte formatul An-Lună-Zi (ex: 2024-10-25)!");

        } catch (Exception e) {
            showAlert("Eroare Bază de Date", "Eroare la modificarea pacientului: " + e.getMessage());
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