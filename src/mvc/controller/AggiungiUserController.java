package mvc.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import mvc.model.Utente;
import mvc.model.enums.Ruolo;

public class AggiungiUserController {

    @FXML
    TextField usernameField;
    @FXML
    PasswordField passwordField;
    @FXML
    ComboBox<Ruolo> ruoloComboBox;

    @FXML
    private void initialize() {
        ruoloComboBox.setItems(FXCollections.observableArrayList(Ruolo.values()));
    }

    public Utente aggiungi() {
        if (ruoloComboBox.getValue() == null) return null;
        String hash = PasswordHasher.getInstance().hashHex(passwordField.getText());
        Utente nuovo = new Utente(usernameField.getText(), hash, ruoloComboBox.getValue());
        DAOFactory.getInstance().getUtenteDAO().insert(nuovo);

        Stage stage = (Stage) usernameField.getScene().getWindow();
        stage.close();

        return nuovo;
    }
}
