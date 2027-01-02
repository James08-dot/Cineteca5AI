package mvc.controller;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import mvc.model.Socio;
import mvc.model.Utente;
import mvc.model.enums.Ruolo;

import java.util.List;

public class SociPaneController {

    @FXML
    TableView<Socio> sociTable;
    @FXML
    TableColumn<Socio, String> colTessera;
    @FXML
    TableColumn<Socio, String> colNome;
    @FXML
    TableColumn<Socio, String> colCognome;
    @FXML
    TableColumn<Socio, String> colEmail;
    @FXML
    TableColumn<Socio, String> colTelefono;
    @FXML
    TableColumn<Socio, String> colDataIscrizione;
    @FXML
    TableColumn<Socio, Boolean> colAttivo;

    private final ObservableList<Socio> data = FXCollections.observableArrayList();
    private final KeyCombination logoutShortcut = new KeyCodeCombination(KeyCode.ESCAPE);

    @FXML
    private void initialize() {
        colTessera.setCellValueFactory(new PropertyValueFactory<>("tessera"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colCognome.setCellValueFactory(new PropertyValueFactory<>("cognome"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colDataIscrizione.setCellValueFactory(new PropertyValueFactory<>("data iscrizione"));
        colAttivo.setCellValueFactory(new PropertyValueFactory<>("attivo"));
        sociTable.setItems(data);
        setSoci(DAOFactory.getInstance().getSocioDAO().findAll());
    }

    public void setSoci(List<Socio> lista) {
        data.setAll(lista);
    }

}
