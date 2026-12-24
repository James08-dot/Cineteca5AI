package mvc.controller;

public class Config {

    private static Config instance;

    public static Config getInstance() {
        if (instance == null) instance = new Config();
        return instance;
    }

    private Config() {

    }
}
