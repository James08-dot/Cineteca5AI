package mvc.controller;

import Singleton.SceneHandler;
import javafx.event.ActionEvent;

import java.io.IOException;

public class OspiteSceneController {

    public void sendToLogin(ActionEvent event) throws IOException {
        SceneHandler.getInstance().cambiaScene(event, "/mvc/view/loginScene.fxml", "CinetecaFX — Login");
    }
}
