package mvc.model;

import mvc.model.enums.*;

public class Copia {

    private int codice_inventario;
    private Film film;
    private Supporto supporto;
    private Stato stato;

    public Copia(int codice_inventario, Film film, Supporto supporto, Stato stato) {
        this.codice_inventario = codice_inventario;
        this.film = film;
        this.supporto = supporto;
        this.stato = stato;
    }

    public int getCodice_inventario() {
        return codice_inventario;
    }

    public void setCodice_inventario(int codice_inventario) {
        this.codice_inventario = codice_inventario;
    }

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
    }

    public Supporto getSupporto() {
        return supporto;
    }

    public void setSupporto(Supporto supporto) {
        this.supporto = supporto;
    }

    public Stato getStato() {
        return stato;
    }

    public void setStato(Stato stato) {
        this.stato = stato;
    }
}
