package mvc.controller;

import mvc.model.Utente;

public class Sessione {

    private static Sessione instance;

    public static Sessione getInstance() {
        if (instance == null) instance = new Sessione();
        return instance;
    }

    private Sessione() {
    }

    private boolean keepLoggedIn;
    private Utente utente;

    public void login(Utente utente, boolean keepLoggedIn) {
        this.utente = utente;
        this.keepLoggedIn = keepLoggedIn;
    }

    public void logout() {
        utente = null;
    }
}
