package mvc.controller;

import Singleton.DAOFactory;
import Singleton.PasswordHasher;
import Singleton.SceneHandler;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import DAO.UtenteCSVDAOImpl;
import mvc.model.Utente;
import mvc.model.enums.Ruolo;

public class AggiornaUserController {

    @FXML
    TextField usernameField, tesseraField;
    @FXML
    PasswordField passwordField;
    @FXML
    ComboBox<Ruolo> ruoloComboBox;

    private Utente currentUtente;

    @FXML
    private void initialize() {
        ruoloComboBox.setItems(FXCollections.observableArrayList(Ruolo.values()));
        tesseraField.setVisible(false);
        ruoloComboBox.valueProperty().addListener((ob, precedente, attuale) -> {
            if (tesseraField != null) {
                boolean isSocio = attuale == Ruolo.SOCIO;
                tesseraField.setVisible(isSocio);
                tesseraField.setManaged(isSocio);
                if (!isSocio) tesseraField.clear();
            }
        });
    }

    public void aggiorna() {
        if (usernameField.getText().isEmpty())
            return;

        if (ruoloComboBox.getValue() == Ruolo.SOCIO && tesseraField.getText().isEmpty()) {
            SceneHandler.getInstance().showDialog("La tessera è vuota!", Alert.AlertType.ERROR);
            return;
        }

        String oldUsername = currentUtente.getUsername();
        currentUtente.setUsername(usernameField.getText());
        currentUtente.setRuolo(ruoloComboBox.getValue());
        currentUtente.setTessera(tesseraField.getText());

        if (!passwordField.getText().isEmpty()) {
            String hash = PasswordHasher.getInstance().hashHex(passwordField.getText());
            currentUtente.setPwdHash(hash);
        }

        UtenteCSVDAOImpl dao = DAOFactory.getInstance().getUtenteDAO();
        if (!oldUsername.equals(usernameField.getText())) {
            dao.delete(oldUsername);
            dao.insert(currentUtente);
        } else dao.update(currentUtente);

        Stage stage = (Stage) usernameField.getScene().getWindow();
        stage.close();

    }

    public Utente getCurrentUtente() {
        return currentUtente;
    }

    public void setCurrentUtente(Utente currentUtente) {
        this.currentUtente = currentUtente;
        if (currentUtente != null) {
            usernameField.setText(currentUtente.getUsername());
            ruoloComboBox.setValue(currentUtente.getRuolo());
        }
    }
}