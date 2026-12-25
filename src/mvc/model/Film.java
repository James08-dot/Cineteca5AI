package mvc.model;

import mvc.model.enums.Genere;

public class Film {

    private String codice;
    private String titolo;
    private String durata_min;
    private Genere genere;
    private Regista regista;
    private String trama;
    private String classificazione_eta;

    public Film(String codice, String titolo, String durata_min, Genere genere, Regista regista, String trama, String classificazione_eta) {
        this.codice = codice;
        this.titolo = titolo;
        this.durata_min = durata_min;
        this.genere = genere;
        this.regista = regista;
        this.trama = trama;
        this.classificazione_eta = classificazione_eta;
    }

    public String getCodice() {
        return codice;
    }

    public void setCodice(String codice) {
        this.codice = codice;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public String getDurata_min() {
        return durata_min;
    }

    public void setDurata_min(String durata_min) {
        this.durata_min = durata_min;
    }

    public Genere getGenere() {
        return genere;
    }

    public void setGenere(Genere genere) {
        this.genere = genere;
    }

    public Regista getRegista() {
        return regista;
    }

    public void setRegista(Regista regista) {
        this.regista = regista;
    }

    public String getTrama() {
        return trama;
    }

    public void setTrama(String trama) {
        this.trama = trama;
    }

    public String getClassificazione_eta() {
        return classificazione_eta;
    }

    public void setClassificazione_eta(String classificazione_eta) {
        this.classificazione_eta = classificazione_eta;
    }
}
