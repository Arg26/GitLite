package gitlite.storage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Repository {

    private final Path repositoryPath;
    private final Path objectsPath;
    private final Path refsPath;
    private final Path headPath;
    private final Path indexPath;
    private final Path commitsPath;

    public Repository() {

        repositoryPath = Paths.get(".gitlite");

        objectsPath = repositoryPath.resolve("objects");
        refsPath = repositoryPath.resolve("refs");

        headPath = repositoryPath.resolve("HEAD");
        indexPath = repositoryPath.resolve("index");

        commitsPath = repositoryPath.resolve("commits");
    }

    public void initialize() {

        try {

            if (Files.exists(repositoryPath)) {
                System.out.println("Repository already initialized.");
                return;
            }

            Files.createDirectories(repositoryPath);
            Files.createDirectories(objectsPath);
            Files.createDirectories(refsPath);
            Files.createDirectories(commitsPath);

            Files.writeString(headPath, "main");
            Files.createFile(indexPath);

            Files.writeString(
                    refsPath.resolve("main"),
                    ""
            );

            System.out.println("Initialized empty GitLite repository.");

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

    }

    public void storeBlob(String hash, String content) {

        try {

            Path objectPath = objectsPath.resolve(hash);

            if (Files.exists(objectPath)) {
                return;
            }

            Files.writeString(objectPath, content);

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

    }

    private List<String> readIndex() {

        try {

            return Files.readAllLines(indexPath);

        } catch (IOException e) {

            return new ArrayList<>();

        }

    }

    private void writeIndex(List<String> entries) {

        try {

            Files.write(indexPath, entries);

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

    }

    public void updateIndex(String filename, String hash) {

        List<String> entries = readIndex();

        boolean updated = false;

        for (int i = 0; i < entries.size(); i++) {

            if (entries.get(i).startsWith(filename + "=")) {

                entries.set(i, filename + "=" + hash);
                updated = true;
                break;

            }

        }

        if (!updated) {

            entries.add(filename + "=" + hash);

        }

        writeIndex(entries);

    }

    public List<String> getIndexEntries() {
        return readIndex();
    }

    public List<String> getTrackedFiles() {

        List<String> trackedFiles = new ArrayList<>();

        for (String entry : readIndex()) {

            trackedFiles.add(entry.split("=")[0]);

        }

        return trackedFiles;

    }

    public boolean isTracked(String filename) {

        for (String entry : readIndex()) {

            if (entry.startsWith(filename + "=")) {
                return true;
            }

        }

        return false;

    }

    public String getHash(String filename) {

        for (String entry : readIndex()) {

            String[] parts = entry.split("=");

            if (parts[0].equals(filename)) {
                return parts[1];
            }

        }

        return null;

    }

    public List<Path> getWorkingFiles() {

        List<Path> files = new ArrayList<>();

        try {

            Files.walk(Paths.get("."))
                    .filter(Files::isRegularFile)
                    .filter(path -> !path.startsWith(repositoryPath))
                    .forEach(files::add);

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

        return files;

    }

    public List<String> getBranches() {

        List<String> branches = new ArrayList<>();

        try {

            Files.list(refsPath)
                    .forEach(path ->
                            branches.add(path.getFileName().toString()));

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

        return branches;

    }

    public boolean createBranch(String branchName) {

        try {

            Path branch = refsPath.resolve(branchName);

            if (Files.exists(branch)) {
                return false;
            }

            String currentCommit =
                    getBranchCommit(getCurrentBranch());

            Files.writeString(branch, currentCommit);

            return true;

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

    }

    public String getCurrentBranch() {

        try {

            return Files.readString(headPath).trim();

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

    }

    public String getBranchCommit(String branchName) {

        try {

            Path branch = refsPath.resolve(branchName);

            if (!Files.exists(branch)) {
                return null;
            }

            return Files.readString(branch).trim();

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

    }

    public void updateCurrentBranch(String commitId) {

        try {

            Files.writeString(
                    refsPath.resolve(getCurrentBranch()),
                    commitId
            );

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

    }

    public void checkoutBranch(String branchName) {

        try {

            Files.writeString(headPath, branchName);

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

    }

    public void replaceIndex(List<String> entries) {

        try {

            Files.write(
                    indexPath,
                    entries
            );

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

    }

    public String readBlob(String hash) {

        try {

            return Files.readString(
                    objectsPath.resolve(hash)
            );

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

    }

    public void restoreFile(String filename, String content) {

        try {

            Files.writeString(
                    Paths.get(filename),
                    content
            );

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

    }

    public Path getRepositoryPath() {
        return repositoryPath;
    }

    public Path getObjectsPath() {
        return objectsPath;
    }

    public Path getRefsPath() {
        return refsPath;
    }

    public Path getHeadPath() {
        return headPath;
    }

    public Path getIndexPath() {
        return indexPath;
    }

    public Path getCommitsPath() {
        return commitsPath;
    }

}