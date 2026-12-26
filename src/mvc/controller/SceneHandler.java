package mvc.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;

import java.io.IOException;

public class SceneHandler {

    private static SceneHandler instance;

    private Parent root;
    private Stage stage;
    private Scene scene;

    public static SceneHandler getInstance() {
        if (instance == null) instance = new SceneHandler();
        return instance;
    }

    private SceneHandler() {

    }

    public void changeScene(ActionEvent event, String path) throws IOException {
        root = FXMLLoader.load(getClass().getResource(path));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void showDialog(String msg, AlertType type) {
        Alert alert = new Alert(type, msg);
        alert.show();
    }
}
