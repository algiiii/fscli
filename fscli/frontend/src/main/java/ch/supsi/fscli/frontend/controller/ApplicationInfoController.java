package ch.supsi.fscli.frontend.controller;

import java.io.IOException;
import java.io.InputStream;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;

public class ApplicationInfoController implements IApplicationInfoController {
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
                setDefaultProperties();
                return;
            }
            properties.load(input);
        } catch (IOException e) {
            setDefaultProperties();
        }
    }

    private void setDefaultProperties() {
        properties.setProperty("application.name", "filesystem command interpreter simulator");
        properties.setProperty("application.version", "UNKNOWN");
        properties.setProperty("build.timestamp", "UNKNOWN");
        properties.setProperty("developers", "UNKNOWN");
    }

    @Override
    public String getApplicationName() {
        return properties.getProperty("application.name", "Unknown Application");
    }

    @Override
    public String getVersion() {
        return properties.getProperty("application.version", "UNKNOWN");
    }

    @Override
    public String getBuildTimestamp() {
        String timestamp = properties.getProperty("build.timestamp", "UNKNOWN");
        return formatTimestamp(timestamp);
    }

    private String formatTimestamp(String isoTimestamp) {
        try {
            ZonedDateTime dateTime = ZonedDateTime.parse(isoTimestamp);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm");
            return dateTime.format(formatter);
        } catch (Exception e) {
            return isoTimestamp;
        }
    }

    @Override
    public String getDevelopersString() {
        return properties.getProperty("developers", "UNKNOWN");
    }
}

