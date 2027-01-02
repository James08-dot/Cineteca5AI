package mvc.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.stage.Modality;
import javafx.stage.Stage;
import mvc.model.Copia;
import mvc.model.enums.Stato;
import mvc.model.enums.Supporto;
import Singleton.*;
import java.io.IOException;
import java.util.List;

public class CopiePaneController {
    @FXML
    TableView<Copia> copieTable;
    @FXML
    TableColumn<Copia, Integer> colCodiceInventario;
    @FXML
    TableColumn<Copia, String> colFilm;
    @FXML
    TableColumn<Copia, Supporto> colSupporto;
    @FXML
    TableColumn<Copia, Stato> colStato;

    private final ObservableList<Copia> data = FXCollections.observableArrayList();
    private final KeyCombination logoutShortcut = new KeyCodeCombination(KeyCode.ESCAPE);

    @FXML
    private void initialize() {
        colCodiceInventario.setCellValueFactory(new PropertyValueFactory<>("codice inventario"));
        colFilm.setCellValueFactory(new PropertyValueFactory<>("film"));
        colSupporto.setCellValueFactory(new PropertyValueFactory<>("support"));
        colStato.setCellValueFactory(new PropertyValueFactory<>("stato"));
        copieTable.setItems(data);
        setCopie(DAOFactory.getInstance().getCopiaDAO().findAll());
    }

    public void setCopie(List<Copia> lista) {
        data.setAll(lista);
    }

    @FXML
    public void apriPannelloAggiungiCopia(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("../view/cineasta/aggiungiCopia.fxml"));
        Parent root = loader.load();
        Stage primaryStage = (Stage)((Node)event.getSource()).getScene().getWindow();
        Stage dialog = new Stage();

        dialog.setTitle("Aggiungi nuova copia");
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.initOwner(primaryStage);
        dialog.setScene(new Scene(root));
        dialog.setResizable(false);
        dialog.showAndWait();

        setCopie(DAOFactory.getInstance().getCopiaDAO().findAll());
    }
}
