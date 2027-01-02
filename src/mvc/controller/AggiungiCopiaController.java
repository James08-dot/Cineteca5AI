package mvc.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import mvc.DAO.UtenteCSVDAOImpl;
import mvc.model.Copia;
import mvc.model.Film;
import mvc.model.Utente;
import mvc.model.enums.Ruolo;
import mvc.model.enums.Stato;
import mvc.model.enums.Supporto;

public class AggiungiCopiaController {
    @FXML
    TextField fieldCodiceInventario, fieldFilm;

    @FXML
    ComboBox<Supporto> boxSupporto;

    @FXML
    ComboBox<Stato> boxStato;


    @FXML
    private void initialize() {
        boxSupporto.getItems().setAll(Supporto.values());
        boxStato.getItems().setAll(Stato.values());

        boxSupporto.setValue(Supporto.BLU_RAY);
        boxStato.setValue(Stato.DISPONIBILE);
    }










    public Copia aggiungiCopia() {
        Film f = DAOFactory.getInstance().getFilmDAO().findById(fieldFilm.getText());
        Copia c = new Copia(Integer.parseInt(fieldCodiceInventario.getText()),f, boxSupporto.getValue(),boxStato.getValue());
        DAOFactory.getInstance().getCopiaDAO().insert(c);

        Stage stage = (Stage) fieldCodiceInventario.getScene().getWindow();
        stage.close();

        return c;
    }

}
