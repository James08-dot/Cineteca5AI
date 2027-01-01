package mvc.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCombination;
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

    public void cambiaScene(ActionEvent event, String path, String pageName) throws IOException {
        root = FXMLLoader.load(getClass().getResource(path));
        Object src = event.getSource();
        if (src instanceof Node n)
            stage = (Stage) n.getScene().getWindow();
        else if (src instanceof MenuItem m)
            stage = (Stage) m.getParentPopup().getOwnerWindow();
        else throw new IllegalStateException("Stage non disponibile");
        scene = new Scene(root);
        stage.setTitle(pageName);
        stage.setScene(scene);
        stage.show();
    }

    public void cambiaScene(ActionEvent event, String path) throws IOException {
        cambiaScene(event,path,"CinetecaFX");
    }

    public void showDialog(String msg, AlertType type) {
        Alert alert = new Alert(type, msg);
        if (type == AlertType.CONFIRMATION) alert.showAndWait();
        else alert.show();
    }

    public void aggiungiShortcut(Scene scene, KeyCombination combo, Runnable action) {
        if (scene == null || combo == null || action == null)
            return;
        scene.getAccelerators().put(combo, action);
    }

    public void aggiungiShortcut(KeyCombination combo, Runnable action) throws IOException{
        if (this.scene != null)
            aggiungiShortcut(this.scene, combo, action);
    }
}
