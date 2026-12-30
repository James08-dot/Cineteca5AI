package mvc.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import mvc.DAO.UtenteCSVDAOImpl;
import mvc.model.Utente;
import mvc.model.enums.Ruolo;

import java.util.Optional;

public class AggiornaUserController {

    @FXML
    TextField usernameField;
    @FXML
    PasswordField passwordField;
    @FXML
    ComboBox<Ruolo> ruoloComboBox;

    private Utente currentUtente;

    @FXML
    private void initialize() {
        ruoloComboBox.setItems(FXCollections.observableArrayList(Ruolo.values()));
    }

    public void aggiorna() {
        if (usernameField.getText().isEmpty())
            return;

        String oldUsername = currentUtente.getUsername();
        currentUtente.setUsername(usernameField.getText());
        currentUtente.setRuolo(ruoloComboBox.getValue());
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