package mvc.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import mvc.model.Utente;
import mvc.model.enums.Ruolo;

import java.io.IOException;
import java.util.List;

public class AmministratoreSceneController {

    /*@FXML Button AdduserBtn, updateUserBtn, deleteUserBtn, maxPrestitiBtn, durataPrestitiBtn;
    @FXML TextField searchbar;*/
    @FXML TableView<Utente> utentiTable;
    @FXML TableColumn<Utente, Integer> colCodice;
    @FXML TableColumn<Utente, String> colUsername;
    @FXML TableColumn<Utente, Ruolo> colRuolo;

    private final ObservableList<Utente> data = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colCodice.setCellValueFactory(new PropertyValueFactory<>("codice"));
        colUsername.setCellValueFactory(new PropertyValueFactory<>("username"));
        colRuolo.setCellValueFactory(new PropertyValueFactory<>("ruolo"));
        utentiTable.setItems(data);
        setUtenti(DAOFactory.getInstance().getUtenteDAO().findAll());
    }

    public void setUtenti(List<Utente> lista) {
        data.setAll(lista);
    }

    public void aggiungiUtente(Utente nuovo) {
        data.add(nuovo);
    }

    public void logout(ActionEvent event) throws IOException {
        SceneHandler.getInstance().changeScene(event, "../view/LoginScene.fxml");
    }
}

