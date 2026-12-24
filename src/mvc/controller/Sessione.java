package mvc.controller;

public class Sessione {

    private static Sessione instance;

    public static Sessione getInstance() {
        if (instance == null) instance = new Sessione();
        return instance;
    }

    private Sessione() {

    }
}
