package mvc.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;

public class CineastaSceneController {

    @FXML
    StackPane container;

    private final HashMap<String, Parent> cache = new HashMap<>();
    private final HashMap<String, Object> controllerCache = new HashMap<>();

    private boolean isAdmin;

    @FXML
    private void initialize() {
        switchToPrestiti();
    }

    public void logout(ActionEvent event) throws IOException {
        SceneHandler.getInstance().cambiaScene(event, "../view/ospiteScene.fxml");
    }

    public void switchToPrestiti() {
        mostraView("../view/cineasta/prestitiPane.fxml");
    }

    public void switchToCopie() {
        mostraView("../view/cineasta/copiePane.fxml");
    }

    public void switchToSoci() {
        mostraView("../view/cineasta/sociPane.fxml");
    }

    protected void mostraView(String fxmlPath) {
        if (container == null) return;

        Parent view = cache.get(fxmlPath);
        if (view == null) {
            URL url = getClass().getResource(fxmlPath);
            if (url == null)
                throw new IllegalArgumentException("fxml non valido!");
            try {
                FXMLLoader loader = new FXMLLoader(url);
                view = loader.load();
                cache.put(fxmlPath, view);
                controllerCache.put(fxmlPath, loader.getController());
                container.getChildren().add(view);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else if (!container.getChildren().contains(view))
            container.getChildren().add(view);

        for (Node child : container.getChildren()) {
            boolean attiva = child == view;
            child.setVisible(attiva);
            child.setManaged(attiva);
        }
        view.toFront();
    }

    public void setIsAdmin(boolean isAdmin) {
        this.isAdmin = isAdmin;
    }
}