package Singleton;

import mvc.model.Utente;

public class Sessione {

    private static Sessione instance;

    public static Sessione getInstance() {
        if (instance == null) instance = new Sessione();
        return instance;
    }

    private Sessione() {
    }

    private boolean autenticato;
    private Utente utenteCorrente;

    public void login(Utente utenteCorrente) {
        this.utenteCorrente = utenteCorrente;
    }

    public void logout() {
        utenteCorrente = null;
    }

    public Utente getUtente() {
        return utenteCorrente;
    }

    public boolean isAutenticato() {
        return autenticato;
    }
}
