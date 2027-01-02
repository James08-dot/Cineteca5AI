package mvc.controller;

import Singleton.Config;
import Singleton.DAOFactory;
import Singleton.SceneHandler;
import Singleton.Sessione;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.stage.Modality;
import javafx.stage.Stage;
import mvc.model.Utente;
import mvc.model.enums.Ruolo;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AmministratorePaneController extends CineastaSceneController{

    @FXML TextField searchbar;
    @FXML TableView<Utente> utentiTable;
    @FXML TableColumn<Utente, String> colUsername;
    @FXML TableColumn<Utente, Ruolo> colRuolo;

    @FXML TextField maxPrestitiField, durataMaxField;

    private final ObservableList<Utente> data = FXCollections.observableArrayList();
    private final KeyCombination logoutShortcut = new KeyCodeCombination(KeyCode.ESCAPE);

    @FXML @Override protected void initialize() {
        colUsername.setCellValueFactory(new PropertyValueFactory<>("username"));
        colRuolo.setCellValueFactory(new PropertyValueFactory<>("ruolo"));
        utentiTable.setItems(data);
        setUtenti(DAOFactory.getInstance().getUtenteDAO().findAll());
    }

    public void setUtenti(List<Utente> lista) {
        data.setAll(lista);
    }

    public void logout(ActionEvent event) throws IOException {
        SceneHandler.getInstance().cambiaScene(event, "../view/ospiteScene.fxml", "CinetecaFX");
        Sessione.getInstance().logout();
    }

    public void aggiungiUtente(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("../view/amministratore/aggiungiUtente.fxml"));
        Parent root = loader.load();
        Stage primaryStage = (Stage)((Node)event.getSource()).getScene().getWindow();
        Stage dialog = new Stage();

        dialog.setTitle("Aggiungi nuovo utente");
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.initOwner(primaryStage);
        dialog.setScene(new Scene(root));
        dialog.setResizable(false);
        dialog.showAndWait();

        setUtenti(DAOFactory.getInstance().getUtenteDAO().findAll());
    }

    public void aggiornaUtente(ActionEvent event) throws IOException {
        Utente selezionato = utentiTable.getSelectionModel().getSelectedItem();
        if (selezionato == null) {
            SceneHandler.getInstance().showDialog("Nessun utente selezionato! Seleziona un utente", Alert.AlertType.WARNING);
            return;
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource("../view/amministratore/aggiornaUtente.fxml"));
        Parent root = loader.load();
        AggiornaUserController controller = loader.getController();
        controller.setCurrentUtente(selezionato);

        Stage dialog = new Stage();
        Stage primaryStage = (Stage)((Node)event.getSource()).getScene().getWindow();

        dialog.setTitle("Aggiorna un utente");
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.initOwner(primaryStage);
        dialog.setScene(new Scene(root));
        dialog.setResizable(false);
        dialog.showAndWait();

        setUtenti(DAOFactory.getInstance().getUtenteDAO().findAll());
    }

    public void rimuoviUtente() {
        Utente selezionato = utentiTable.getSelectionModel().getSelectedItem();

        if (selezionato == null) {
            SceneHandler.getInstance().showDialog("Nessun utente selezionato! Seleziona un utente", Alert.AlertType.WARNING);
            return;
        }

        if (selezionato.getUsername().equals(Sessione.getInstance().getUtente().getUsername())) {
            SceneHandler.getInstance().showDialog("Questa operazione è non permessa!", Alert.AlertType.WARNING);
            return;
        }

        DAOFactory.getInstance().getUtenteDAO().delete(selezionato.getUsername());
        setUtenti(DAOFactory.getInstance().getUtenteDAO().findAll());
    }

    public int getMaxPrestiti() {
        try {
            return Integer.parseInt(maxPrestitiField.getText());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public int getDurataMax() {
        try {
            return Integer.parseInt(durataMaxField.getText());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public void search() {
        ArrayList<Utente> tmp = new ArrayList<>(Arrays.asList(DAOFactory.getInstance().getUtenteDAO().findById(searchbar.getText())));
        setUtenti(tmp);
    }

    public void reset() {
        searchbar.clear();
        setUtenti(DAOFactory.getInstance().getUtenteDAO().findAll());
    }

    public void salvaConfig() {
        Config.getInstance().set("max.prestiti", Integer.toString(getMaxPrestiti()));
        Config.getInstance().set("max.durataGiorni", Integer.toString(getDurataMax()));
    }
}
