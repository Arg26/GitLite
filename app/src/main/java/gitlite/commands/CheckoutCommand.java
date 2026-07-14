package gitlite.commands;

import gitlite.storage.Commit;
import gitlite.storage.Repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CheckoutCommand implements Command {

    private final String branchName;

    public CheckoutCommand(String branchName) {
        this.branchName = branchName;
    }

    @Override
    public void execute() {

        Repository repository = new Repository();

        if (!repository.getBranches().contains(branchName)) {

            System.out.println("Branch does not exist.");
            return;

        }

        try {

            String commitId =
                    repository.getBranchCommit(branchName);

            repository.checkoutBranch(branchName);

            if (commitId == null || commitId.isBlank()) {

                repository.replaceIndex(
                        java.util.Collections.emptyList()
                );

                System.out.println(
                        "Switched to branch '" + branchName + "'"
                );

                return;

            }

            Path commitFile =
                    repository.getCommitsPath()
                            .resolve(commitId);

            if (!Files.exists(commitFile)) {

                System.out.println("Commit not found.");
                return;

            }

            Commit commit =
                    Commit.deserialize(
                            Files.readString(commitFile)
                    );

            for (String entry : commit.getFiles()) {

                String[] parts = entry.split("=");

                String filename = parts[0];
                String hash = parts[1];

                String content =
                        repository.readBlob(hash);

                repository.restoreFile(
                        filename,
                        content
                );

            }

            repository.replaceIndex(
                    commit.getFiles()
            );

            System.out.println(
                    "Switched to branch '" + branchName + "'"
            );

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

    }

}