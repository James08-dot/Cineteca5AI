package mvc.controller;

import javafx.event.ActionEvent;
import java.io.IOException;

public class BibliotecarioSceneController {
    public void logout(ActionEvent event) throws IOException {
        SceneHandler.getInstance().changeScene(event, "../view/LoginScene.fxml");
    }
}
