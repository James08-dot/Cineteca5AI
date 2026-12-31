package mvc.controller;

import java.io.File;

public class Config {

    private static Config instance;

    private File properties;

    public static Config getInstance() {
        if (instance == null) instance = new Config();
        return instance;
    }

    private Config() {
        properties = new File("data/config.properties");
    }
}
