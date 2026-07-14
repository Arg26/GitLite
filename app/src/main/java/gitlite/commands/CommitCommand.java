package gitlite.commands;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import gitlite.storage.Commit;
import gitlite.storage.Repository;

public class CommitCommand implements Command {

    private final String message;

    public CommitCommand(String message) {
        this.message = message;
    }

    @Override
    public void execute() {

        Repository repository = new Repository();

        try {

            if (repository.getIndexEntries().isEmpty()) {

                System.out.println("Nothing to commit.");
                return;

            }

            String parent =
                    repository.getBranchCommit(
                            repository.getCurrentBranch()
                    );

            if (parent != null && parent.isBlank()) {
                parent = null;
            }

            List<String> files =
                    repository.getIndexEntries();

            Commit commit =
                    new Commit(
                            message,
                            parent,
                            files
                    );

            String id =
                    String.valueOf(System.currentTimeMillis());

            Path commitFile =
                    repository.getCommitsPath()
                            .resolve(id);

            Files.writeString(
                    commitFile,
                    commit.serialize()
            );

            repository.updateCurrentBranch(id);

            System.out.println("Committed: " + id);

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

    }
}