package gitlite.commands;

import gitlite.storage.Repository;
import gitlite.util.HashUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class StatusCommand implements Command {

    @Override
    public void execute() {

        Repository repository = new Repository();

        System.out.println("GitLite Status");
        System.out.println();

        printStagedFiles(repository);
        System.out.println();

        printModifiedFiles(repository);
        System.out.println();

        printUntrackedFiles(repository);

    }

    private void printStagedFiles(Repository repository) {

        System.out.println("Staged Files:");

        for (String entry : repository.getIndexEntries()) {

            String filename = entry.split("=")[0];

            System.out.println("    " + filename);

        }

    }

    private void printModifiedFiles(Repository repository) {

        System.out.println("Modified Files:");

        for (String entry : repository.getIndexEntries()) {

            String[] parts = entry.split("=");

            String filename = parts[0];
            String storedHash = parts[1];

            Path file = Paths.get(filename);

            if (!Files.exists(file)) {
                continue;
            }

            try {

                String content = Files.readString(file);

                String currentHash = HashUtil.sha1(content);

                if (!currentHash.equals(storedHash)) {

                    System.out.println("    " + filename);

                }

            } catch (IOException e) {

                throw new RuntimeException(e);

            }

        }

    }

    private void printUntrackedFiles(Repository repository) {

        System.out.println("Untracked Files:");

        try {

            Files.list(Paths.get("."))
                    .filter(Files::isRegularFile)
                    .forEach(path -> {

                        String filename = path.getFileName().toString();

                        boolean tracked = false;

                        for (String entry : repository.getIndexEntries()) {

                            if (entry.startsWith(filename + "=")) {

                                tracked = true;
                                break;

                            }

                        }

                        if (!tracked) {

                            System.out.println("    " + filename);

                        }

                    });

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

    }

}