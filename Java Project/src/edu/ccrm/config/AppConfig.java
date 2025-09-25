package edu.ccrm.config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

/**
 * AppConfig manages application-wide configuration using the Singleton pattern.
 * This ensures that there is only one instance of configuration settings
 * throughout the application's lifecycle. It loads settings from a
 * 'config.properties' file.
 */
public class AppConfig {

    // The single instance of AppConfig (Singleton pattern)
    private static AppConfig instance;
    private final Properties properties;

    /**
     * Private constructor to prevent direct instantiation.
     * It loads the configuration properties from the file.
     */
    private AppConfig() {
        properties = new Properties();
        try (InputStream input = AppConfig.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                System.out.println("Sorry, unable to find config.properties. Using default paths.");
                // Set default properties if file is not found
                properties.setProperty("data.folder.path", "data");
                properties.setProperty("backup.folder.path", "backups");
            } else {
                properties.load(input);
            }
        } catch (IOException ex) {
            ex.printStackTrace();
            // Fallback to defaults in case of an error
            properties.setProperty("data.folder.path", "data");
            properties.setProperty("backup.folder.path", "backups");
        }
    }

    /**
     * Provides the global access point to the Singleton instance.
     * This method is thread-safe.
     *
     * @return The single instance of AppConfig.
     */
    public static synchronized AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    /**
     * Gets the configured path for the data directory.
     * @return Path object for the data directory.
     */
    public Path getDataFolderPath() {
        return Paths.get(properties.getProperty("data.folder.path", "data"));
    }

    /**
     * Gets the configured path for the backup directory.
     * @return Path object for the backup directory.
     */
    public Path getBackupFolderPath() {
        return Paths.get(properties.getProperty("backup.folder.path", "backups"));
    }
}
