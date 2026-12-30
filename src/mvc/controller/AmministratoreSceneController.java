package mvc.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import mvc.model.Utente;
import mvc.model.enums.Ruolo;

import java.io.IOException;
import java.util.List;

public class AmministratoreSceneController {

    //@FXML TextField searchbar;
    @FXML TableView<Utente> utentiTable;
    @FXML TableColumn<Utente, String> colUsername;
    @FXML TableColumn<Utente, Ruolo> colRuolo;

    private final ObservableList<Utente> data = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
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

    public void aggiungiUtenteUI(ActionEvent event) throws IOException {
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

        AggiungiUserController aggiungiUserController = loader.getController();
        setUtenti(DAOFactory.getInstance().getUtenteDAO().findAll());
    }
}

