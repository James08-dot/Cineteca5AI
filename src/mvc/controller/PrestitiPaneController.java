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
import mvc.model.Film;
import mvc.model.Prestito;
import mvc.model.Utente;
import mvc.model.Copia;
import mvc.model.enums.Ruolo;
import mvc.model.enums.Stato;

import java.util.List;

public class PrestitiPaneController {
    @FXML
    TableView<Prestito> prestitiTable;
    @FXML
    TableColumn<Prestito, Integer> colCodice;
    @FXML
    TableColumn<Prestito, String> colCopia;
    @FXML
    TableColumn<Prestito, String> colFilm;
    @FXML
    TableColumn<Prestito, String> colDataScadenza;
    @FXML
    TableColumn<Prestito, Stato> colStato;

    private final ObservableList<Prestito> data = FXCollections.observableArrayList();
    private final KeyCombination logoutShortcut = new KeyCodeCombination(KeyCode.ESCAPE);

    @FXML
    private void initialize() {
        colCodice.setCellValueFactory(new PropertyValueFactory<>("codice"));
        colCopia.setCellValueFactory(new PropertyValueFactory<>("copia"));
        colFilm.setCellValueFactory(new PropertyValueFactory<>("film"));
        colDataScadenza.setCellValueFactory(new PropertyValueFactory<>("data scadenza"));
        colStato.setCellValueFactory(new PropertyValueFactory<>("stato"));
        prestitiTable.setItems(data);
        setPrestiti(DAOFactory.getInstance().getPrestitoDAO().findAll());
    }

    public void setPrestiti(List<Prestito> lista) {
        data.setAll(lista);
    }
}
