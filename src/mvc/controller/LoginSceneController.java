package mvc.controller;

import Singleton.DAOFactory;
import Singleton.PasswordHasher;
import Singleton.SceneHandler;
import Singleton.Sessione;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import mvc.model.Utente;

import java.io.IOException;

public class LoginSceneController {

    @FXML TextField usernameField;
    @FXML PasswordField pwdField;
    @FXML CheckBox sessionCheckBox;

    @FXML
    private void initialize() {
        Sessione sessione = Sessione.getInstance();
        boolean keep = sessione.isAutenticato();
        if (keep) {
            sessionCheckBox.setSelected(keep);
            usernameField.setText(sessione.getUtente().getUsername());
        }
    }

    public void login(ActionEvent event) throws IOException {
        if (usernameField.getText().isEmpty() || pwdField.getText().isEmpty()) {
            SceneHandler.getInstance().showDialog("Le credenziali sono vuote!", Alert.AlertType.ERROR);
            return;
        }
        Utente u = auth(usernameField.getText(), pwdField.getText());
        if (u == null) {
            SceneHandler.getInstance().showDialog("Username e/o password sono errati!", Alert.AlertType.ERROR);
            return;
        }

        Sessione.getInstance().login(u);

        switch (u.getRuolo()){
            case AMMINISTRATORE: SceneHandler.getInstance().cambiaScene(event, "/mvc/view/cineasta/cineastaScene.fxml", "CinetecaFX — Amministratore"); break;
            case CINEASTA: SceneHandler.getInstance().cambiaScene(event, "/mvc/view/cineasta/cineastaScene.fxml", "CinetecaFX — Cineasta"); break;
            case SOCIO: SceneHandler.getInstance().cambiaScene(event, "/mvc/view/socio/socioScene.fxml", "CinetecaFX — Socio"); break;
        }
    }

    public void sendToCreateAccountPage(ActionEvent event) throws IOException {
        SceneHandler.getInstance().cambiaScene(event, "/mvc/view/creaAccountScene.fxml", "CinetecaFX — Crea nuovo account");
    }

    private Utente auth(String username, String passwd) {
        Utente u = DAOFactory.getInstance().getUtenteDAO().findById(username);
        boolean check = PasswordHasher.getInstance().verifyHash(passwd, u.getPwdHash());
        if (u == null || u.getPwdHash() == null) {
            return null;
        }
        return check ? u : null;
    }

    public void goBack(ActionEvent event) throws IOException {
        SceneHandler.getInstance().cambiaScene(event, "/mvc/view/ospiteScene.fxml");
    }
}