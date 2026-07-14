package gitlite;

import gitlite.commands.BranchCommand;
import gitlite.commands.InitCommand;
import gitlite.storage.Repository;
import org.junit.jupiter.api.*;

import java.nio.file.Files;

import static org.junit.jupiter.api.Assertions.*;

public class BranchCommandTest {

    @BeforeEach
    void setup() {
        TestUtils.deleteRepository();
    }

    @AfterEach
    void cleanup() {
        TestUtils.deleteRepository();
    }

    @Test
    void branchIsCreated() {

        new InitCommand().execute();

        new BranchCommand("feature").execute();

        Repository repository = new Repository();

        assertTrue(
                Files.exists(
                        repository.getRefsPath()
                                .resolve("feature")
                )
        );
    }
}