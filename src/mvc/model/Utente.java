package mvc.model;

import mvc.model.enums.Ruolo;

public class Utente {

    private String username, pwdHash;
    private Ruolo ruolo;

    public Utente(String username, String pwdHash, Ruolo ruolo) {
        this.username = username.trim();
        this.pwdHash = pwdHash;
        this.ruolo = ruolo;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username.trim();
    }

    public String getPwdHash() {
        return pwdHash;
    }

    public void setPwdHash(String pwdHash) {
        this.pwdHash = pwdHash;
    }

    public Ruolo getRuolo() {
        return ruolo;
    }

    public void setRuolo(Ruolo ruolo) {
        this.ruolo = ruolo;
    }

}
