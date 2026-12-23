package mvc.model;

public class Prestito {

    private int codice;
    private Copia copia;
    private Socio socio;
    private String data_inizio, data_scadenza, data_restituzione;

    public Prestito(int codice, Copia copia, Socio socio, String data_inizio, String data_scadenza, String data_restituzione) {
        this.codice = codice;
        this.copia = copia;
        this.socio = socio;
        this.data_inizio = data_inizio;
        this.data_scadenza = data_scadenza;
        this.data_restituzione = data_restituzione;
    }

    public int getCodice() {
        return codice;
    }

    public void setCodice(int codice) {
        this.codice = codice;
    }

    public Copia getCopia() {
        return copia;
    }

    public void setCopia(Copia copia) {
        this.copia = copia;
    }

    public Socio getSocio() {
        return socio;
    }

    public void setSocio(Socio socio) {
        this.socio = socio;
    }

    public String getData_inizio() {
        return data_inizio;
    }

    public void setData_inizio(String data_inizio) {
        this.data_inizio = data_inizio;
    }

    public String getData_scadenza() {
        return data_scadenza;
    }

    public void setData_scadenza(String data_scadenza) {
        this.data_scadenza = data_scadenza;
    }

    public String getData_restituzione() {
        return data_restituzione;
    }

    public void setData_restituzione(String data_restituzione) {
        this.data_restituzione = data_restituzione;
    }
}
