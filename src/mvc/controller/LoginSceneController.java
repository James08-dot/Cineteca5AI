package mvc.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import mvc.DAO.UtenteCSVDAOImpl;
import mvc.model.Utente;
import mvc.model.enums.Ruolo;

import java.io.IOException;
import java.util.Optional;

public class LoginSceneController {

    @FXML TextField usernameField;
    @FXML PasswordField pwdField;
    @FXML CheckBox sessionCheckBox;
    @FXML Label errorLabel;
    private UtenteCSVDAOImpl utente;

    public LoginSceneController() {
        utente = new UtenteCSVDAOImpl();
    }

    public void login(ActionEvent event) throws IOException {
        errorLabel.setText("");
        if (usernameField.getText().isEmpty() || pwdField.getText().isEmpty()) {
            errorLabel.setText("Le credenziali sono vuote!");
            return;
        }
        Utente u = auth(usernameField.getText(), pwdField.getText());
        if (u == null) {
            errorLabel.setText("Username e/o password sono errati!");
            return;
        }
        if (u.getRuolo() == Ruolo.AMMINISTRATORE) {
            SceneHandler.getInstance().changeScene(event, "../view/amministratoreScene.fxml", "CinetecaFX — Amministratore");
        }
        else if (u.getRuolo() == Ruolo.BIBLIOTECARIO) {
            SceneHandler.getInstance().changeScene(event, "../view/bibliotecarioScene.fxml", "CinetecaFX — Bibliotecario");
        }
    }

    private Utente auth(String username, String passwd) {
        Optional<Utente> opt = utente.findById(username);
        if (opt.isEmpty()) // se utente è presente & se passwd corrisponde
            return null;
        Utente u = opt.get();
        boolean check = PasswordHasher.getInstance().verifyHash(passwd, u.getPwdHash());
        return check ? u : null;
    }
}