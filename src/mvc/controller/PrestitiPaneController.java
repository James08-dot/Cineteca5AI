package mvc.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import mvc.model.Prestito;

public class PrestitiPaneController {

    @FXML
    TableView<Prestito> prestitoTableView;

    @FXML
    TableColumn<Prestito, Integer> codiceCol;
}
