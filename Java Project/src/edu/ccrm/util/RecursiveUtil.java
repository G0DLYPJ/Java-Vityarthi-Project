package edu.ccrm.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

/**
 * A utility class to demonstrate recursive operations.
 */
public class RecursiveUtil {

    /**
     * Recursively calculates the total size of a directory.
     * It uses Files.walk and a stream to process all files.
     *
     * @param path The path of the directory.
     * @return The total size in bytes.
     */
    public static long calculateDirectorySize(Path path) {
        try (Stream<Path> walk = Files.walk(path)) {
            return walk
                .filter(Files::isRegularFile)
                .mapToLong(p -> {
                    try {
                        return Files.size(p);
                    } catch (IOException e) {
                        System.err.println("Failed to get size for " + p + ": " + e);
                        return 0L;
                    }
                })
                .sum();
        } catch (IOException e) {
            System.err.println("Could not walk directory " + path + ": " + e);
            return 0L;
        }
    }
}