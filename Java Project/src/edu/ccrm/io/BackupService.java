package edu.ccrm.io;

import edu.ccrm.config.AppConfig;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * BackupService handles the creation of timestamped backups of the application data.
 * It uses Java NIO.2 for file operations.
 */
public class BackupService {

    private final Path dataFolderPath;
    private final Path backupBaseFolderPath;

    public BackupService() {
        AppConfig config = AppConfig.getInstance();
        this.dataFolderPath = config.getDataFolderPath();
        this.backupBaseFolderPath = config.getBackupFolderPath();
    }
    
    public Path getBackupBasePath() {
        return backupBaseFolderPath;
    }

    /**
     * Creates a timestamped backup of all files in the data directory.
     * @return The path to the newly created backup directory.
     * @throws IOException if an I/O error occurs.
     */
    public Path createBackup() throws IOException {
        // 1. Create a timestamped folder name
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        Path backupDir = backupBaseFolderPath.resolve(timestamp);

        // 2. Create the directories if they don't exist
        Files.createDirectories(backupDir);

        // 3. Walk through the data directory and copy files
        // A simple copy for this project. In a real app, you might zip the files.
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dataFolderPath)) {
            for (Path file : stream) {
                if (Files.isRegularFile(file)) {
                    Files.copy(file, backupDir.resolve(file.getFileName()), StandardCopyOption.REPLACE_EXISTING);
                }
            }
        }
        
        System.out.println("Backup created at: " + backupDir);
        return backupDir;
    }
}
