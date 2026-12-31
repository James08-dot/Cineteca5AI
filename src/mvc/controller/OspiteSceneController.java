package mvc.controller;

import javafx.event.ActionEvent;

import java.io.IOException;

public class OspiteSceneController {

    public void sendToLogin(ActionEvent event) throws IOException {
        SceneHandler.getInstance().cambiaScene(event, "../view/loginScene.fxml", "CinetecaFX — Login");
    }
}
