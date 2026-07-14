package gitlite;

import gitlite.commands.AddCommand;
import gitlite.commands.CommitCommand;
import gitlite.commands.InitCommand;
import gitlite.storage.Repository;
import org.junit.jupiter.api.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;

public class CommitCommandTest {

    @BeforeEach
    void setup() {
        TestUtils.deleteRepository();
        TestUtils.deleteFile("hello.txt");
    }

    @AfterEach
    void cleanup() {
        TestUtils.deleteRepository();
        TestUtils.deleteFile("hello.txt");
    }

    @Test
    void commitCreatesCommit() throws Exception {

        new InitCommand().execute();

        Files.writeString(
                Paths.get("hello.txt"),
                "Hello GitLite"
        );

        new AddCommand("hello.txt").execute();

        new CommitCommand("Initial Commit").execute();

        Repository repository = new Repository();

        assertTrue(
                Files.list(repository.getCommitsPath())
                        .findAny()
                        .isPresent()
        );

        assertFalse(
                repository.getCurrentBranch().isEmpty()
        );
    }
}