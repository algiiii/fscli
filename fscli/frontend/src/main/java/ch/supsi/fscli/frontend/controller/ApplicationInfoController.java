package ch.supsi.fscli.frontend.controller;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ApplicationInfoController {
    private static ApplicationInfoController instance;
    
    private final Properties properties;
    private static final String PROPERTIES_FILE = "/application.properties";
    
    private ApplicationInfoController() {
        properties = new Properties();
        loadProperties();
    }
    
    public static ApplicationInfoController getInstance() {
        if (instance == null) {
            instance = new ApplicationInfoController();
        }
        return instance;
    }
    
    private void loadProperties() {
        try (InputStream input = getClass().getResourceAsStream(PROPERTIES_FILE)) {
            if (input == null) {
                System.err.println("Unable to find " + PROPERTIES_FILE);
                setDefaultProperties();
                return;
            }
            properties.load(input);
        } catch (IOException e) {
            System.err.println("Error loading properties: " + e.getMessage());
            setDefaultProperties();
        }
    }
    
    private void setDefaultProperties() {
        properties.setProperty("application.name", "filesystem command interpreter simulator");
        properties.setProperty("application.version", "UNKNOWN");
        properties.setProperty("build.timestamp", "UNKNOWN");
        properties.setProperty("developers", "UNKNOWN");
    }
    
    public String getApplicationName() {
        return properties.getProperty("application.name", "Unknown Application");
    }
    
    public String getVersion() {
        return properties.getProperty("application.version", "UNKNOWN");
    }
    
    public String getBuildTimestamp() {
        return properties.getProperty("build.timestamp", "UNKNOWN");
    }
    
    public String getDevelopersString() {
        return properties.getProperty("developers", "UNKNOWN");
    }
    
    public Properties getProperties() {
        return properties;
    }
}

