package mvc.model.enums;

public enum Ruolo {
    BIBLIOTECARIO("bibliotecario"),
    AMMINISTRATORE("amministratore");

    final String username;

    Ruolo(String username) {
        this.username = username;
    }

    public String getUsername() { return username; }
}
