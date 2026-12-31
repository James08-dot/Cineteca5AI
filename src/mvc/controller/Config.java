package mvc.controller;

import java.io.*;
import java.util.Properties;

public class Config {

    private static Config instance;

    private Properties properties;

    public static Config getInstance() {
        if (instance == null) instance = new Config();
        return instance;
    }

    private Config() {
        properties = new Properties();
        lettura();
    }

    public void lettura() {
        try (FileInputStream configFile = new FileInputStream("data/config.properties")) {
            properties.load(configFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void scrittura() {
        try (FileOutputStream output = new FileOutputStream("data/config.properties")) {
            properties.store(output, "CinetecaFX configs");
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String get(String key) {
        return properties.getProperty(key);
    }

    public void set(String key, String val) {
        properties.setProperty(key, val);
        scrittura();
    }
}
