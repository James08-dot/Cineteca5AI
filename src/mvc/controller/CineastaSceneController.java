package mvc.controller;

import javafx.event.ActionEvent;
import java.io.IOException;

public class CineastaSceneController {
    public void logout(ActionEvent event) throws IOException {
        SceneHandler.getInstance().cambiaScene(event, "../view/LoginScene.fxml", "CinetecaFX — Login");
    }
}
