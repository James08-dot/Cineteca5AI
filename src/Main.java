import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import mvc.DAO.*;
import mvc.controller.DAOFactory;
import mvc.controller.PasswordHasher;
import mvc.model.Utente;
import mvc.model.enums.Ruolo;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("mvc/view/loginScene.fxml"));
        Scene mainScene = new Scene(root);
        stage.setTitle("CinetecaFX — Login");
        stage.setScene(mainScene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();

    }
}
