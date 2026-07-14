package gitlite.commands;

import gitlite.storage.Commit;
import gitlite.storage.Repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class LogCommand implements Command {

    @Override
    public void execute() {

        Repository repository = new Repository();

        try {

            String currentCommitId =
                    repository.getBranchCommit(
                            repository.getCurrentBranch()
                    );

            if (currentCommitId == null || currentCommitId.isBlank()) {

                System.out.println("No commits yet.");
                return;

            }

            while (currentCommitId != null) {

                Path commitFile =
                        repository.getCommitsPath()
                                .resolve(currentCommitId);

                if (!Files.exists(commitFile)) {
                    break;
                }

                Commit commit =
                        Commit.deserialize(
                                Files.readString(commitFile)
                        );

                System.out.println("commit " + currentCommitId);
                System.out.println("Date: " + commit.getTimestamp());
                System.out.println();
                System.out.println("    " + commit.getMessage());
                System.out.println();

                currentCommitId = commit.getParent();

            }

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

    }

}