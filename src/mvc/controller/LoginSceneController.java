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

    @FXML
    TextField usernameField;
    @FXML
    PasswordField pwdField;
    @FXML
    CheckBox sessionCheckBox;

    private UtenteCSVDAOImpl utente;

    public LoginSceneController() {
        utente = new UtenteCSVDAOImpl();
    }

    public void login(ActionEvent event) throws IOException{
        if (usernameField.getText().isEmpty() || pwdField.getText().isEmpty()) return;
        Utente u = auth(usernameField.getText(), pwdField.getText()).get();
        if (u.getRuolo() == Ruolo.AMMINISTRATORE) {
            SceneHandler.getInstance().changeScene(event, "../view/amministratoreScene.fxml");
        }
        else if (u.getRuolo() == Ruolo.BIBLIOTECARIO) {
            SceneHandler.getInstance().changeScene(event, "../view/bibliotecarioScene.fxml");
        }
    }

    private Optional<Utente> auth(String username, String passwd) {
        Optional<Utente> opt = utente.findById(username);
        if (opt.isPresent()) // se utente è presente & se passwd corrisponde
            return opt;
        return Optional.empty();
    }
}