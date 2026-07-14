package gitlite;

import java.io.IOException;
import java.nio.file.*;
import java.util.Comparator;

public class TestUtils {

    public static void deleteRepository() {

        Path repo = Paths.get(".gitlite");

        if (!Files.exists(repo)) {
            return;
        }

        try {

            Files.walk(repo)
                    .sorted(Comparator.reverseOrder())
                    .forEach(path -> {
                        try {
                            Files.delete(path);
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    });

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void deleteFile(String filename) {

        try {
            Files.deleteIfExists(Paths.get(filename));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}