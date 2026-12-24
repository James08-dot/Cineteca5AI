package mvc.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import mvc.model.enums.Ruolo;

import java.io.IOException;

public class LoginSceneController {

    @FXML
    TextField usernameField;
    @FXML
    PasswordField pwdField;

    Parent root;
    Stage stage;
    Scene scene;

    public void login(ActionEvent event) throws IOException{
        if (credentialsCorrect(usernameField.getText(), pwdField.getText())) {
            if (Ruolo.AMMINISTRATORE.getUsername().equals(usernameField.getText())) {
                root = FXMLLoader.load(getClass().getResource("../view/amministratoreScene.fxml"));
                stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
                scene = new Scene(root);
                stage.setScene(scene);
                stage.show();
            }
            else if (Ruolo.BIBLIOTECARIO.getUsername().equals(usernameField.getText())) {
                root = FXMLLoader.load(getClass().getResource("../view/bibliotecarioScene.fxml"));
                stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
                scene = new Scene(root);
                stage.setScene(scene);
                stage.show();
            }
        }
    }

    private boolean credentialsCorrect(String username, String passwd) {
        return true;
    }
}