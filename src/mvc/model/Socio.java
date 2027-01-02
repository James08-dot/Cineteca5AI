package mvc.model;

public class Socio {

    private String tessera;
    private String nome, cognome, email, telefono, data_iscrizione;
    private boolean attivo;

    public Socio(String tessera, String nome, String cognome, String email, String telefono, String data_iscrizione, boolean attivo) {
        this.tessera = tessera;
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.telefono = telefono;
        this.data_iscrizione = data_iscrizione;
        this.attivo = attivo;
    }

    public String getTessera() {
        return tessera;
    }

    public void setTessera(String tessera) {
        this.tessera = tessera;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getData_iscrizione() {
        return data_iscrizione;
    }

    public void setData_iscrizione(String data_iscrizione) {
        this.data_iscrizione = data_iscrizione;
    }

    public boolean isAttivo() {
        return attivo;
    }

    public Boolean getAttivo() {
        return attivo;
    }
    public void setAttivo(boolean attivo) {
        this.attivo = attivo;
    }


}
