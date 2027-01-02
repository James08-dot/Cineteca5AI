package mvc.controller;

import Singleton.DAOFactory;
import Singleton.PasswordHasher;
import Singleton.SceneHandler;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import mvc.model.Utente;
import mvc.model.enums.Ruolo;

import java.io.IOException;

public class CreaAccountController {

    @FXML
    TextField usernameField, tesseraField;
    @FXML
    PasswordField pwdField;

    public void sendToLogin(ActionEvent event) throws IOException {
        SceneHandler.getInstance().cambiaScene(event, "/mvc/view/loginScene.fxml", "CinetecaFX — Login");
    }

    public void creaNuovoAccount(ActionEvent event) throws IOException {
        DAOFactory dao = DAOFactory.getInstance();
        if (usernameField.getText().isEmpty() || pwdField.getText().isEmpty() || tesseraField.getText().isEmpty()) {
            SceneHandler.getInstance().showDialog("Le credenziali sono vuote!", Alert.AlertType.ERROR);
            return;
        }
        String hash = PasswordHasher.getInstance().hashHex(pwdField.getText());
        Utente nuovo = new Utente(usernameField.getText().trim(), hash, Ruolo.SOCIO, tesseraField.getText());

        if (dao.getUtenteDAO().findById(usernameField.getText()) != null) {
            SceneHandler.getInstance().showDialog("Esiste già questo utente!", Alert.AlertType.ERROR);
            return;
        }

        dao.getUtenteDAO().insert(nuovo);

        SceneHandler.getInstance().showDialog("Account creato!", Alert.AlertType.INFORMATION);
        sendToLogin(event);
    }
}
