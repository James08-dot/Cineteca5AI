package mvc.controller;

import Singleton.SceneHandler;
import Singleton.Sessione;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import mvc.model.enums.Ruolo;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;

public class CineastaSceneController {

    @FXML
    StackPane container;
    @FXML
    Button adminViewBtn;
    @FXML
    Label welcomeLabel, ruoloLabel;

    private final HashMap<String, Parent> cache = new HashMap<>();
    private final HashMap<String, Object> controllerCache = new HashMap<>();

    @FXML
    protected void initialize() {
        welcomeLabel.setText("Benvenuto, "+Sessione.getInstance().getUtente().getUsername());
        ruoloLabel.setText("Ruolo: "+Sessione.getInstance().getUtente().getRuolo());
        switchToPrestiti();
        if (Sessione.getInstance().getUtente().getRuolo() == Ruolo.AMMINISTRATORE) {
            adminViewBtn.setVisible(true);
            adminViewBtn.setManaged(true);
        } else {
            adminViewBtn.setVisible(false);
            adminViewBtn.setManaged(false);
        }
    }

    public void logout(ActionEvent event) throws IOException {
        SceneHandler.getInstance().cambiaScene(event, "/mvc/view/ospiteScene.fxml");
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

    public void switchToAdmin() {
        mostraView("../view/amministratore/amministratorePane.fxml");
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
}

