package mvc.controller;

import Singleton.DAOFactory;
import Singleton.PasswordHasher;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import mvc.DAO.DAOException;
import mvc.model.Utente;
import mvc.model.enums.Ruolo;

public class AggiungiUserController {

    @FXML
    TextField usernameField, tesseraField;
    @FXML
    PasswordField passwordField;
    @FXML
    ComboBox<Ruolo> ruoloComboBox;

    @FXML
    private void initialize() {
        if (ruoloComboBox != null) {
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
    }

    public Utente aggiungi() {
        if (ruoloComboBox.getValue() == null) return null;
        String hash = PasswordHasher.getInstance().hashHex(passwordField.getText());
        Utente nuovo = new Utente(usernameField.getText(), hash, ruoloComboBox.getValue(), tesseraField.getText());
        DAOFactory.getInstance().getUtenteDAO().insert(nuovo);

        Stage stage = (Stage) usernameField.getScene().getWindow();
        stage.close();

        return nuovo;
    }
}
