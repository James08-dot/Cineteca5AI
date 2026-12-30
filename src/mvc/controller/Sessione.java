package mvc.controller;

public class Sessione {

    private static Sessione instance;

    public static Sessione getInstance() {
        if (instance == null) instance = new Sessione();
        return instance;
    }

    private Sessione() {
    }

    private boolean keepLoggedIn;
    private String username;

    public void login(String username, boolean keepLoggedIn) {
        this.username = username;
        this.keepLoggedIn = keepLoggedIn;
    }

    public void logout() {
        username = null;
    }
}
