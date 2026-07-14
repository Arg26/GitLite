package gitlite.commands;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import gitlite.storage.Repository;
import gitlite.util.HashUtil;

public class AddCommand implements Command {

    private final String filename;

    public AddCommand(String filename) {
        this.filename = filename;
    }

    @Override
    public void execute() {

        Path filePath = Paths.get(filename);

        if (!Files.exists(filePath)) {
            System.out.println("File does not exist: " + filename);
            return;
        }

        try {

            String content = Files.readString(filePath);

            String hash = HashUtil.sha1(content);

            Repository repository = new Repository();

            repository.storeBlob(hash, content);

            repository.updateIndex(filename, hash);

            System.out.println("Added " + filename);

        } catch (IOException e) {

            System.out.println("Failed to read file.");
            e.printStackTrace();

        }

    }
}