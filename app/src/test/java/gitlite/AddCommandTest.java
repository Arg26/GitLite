package gitlite;

import gitlite.commands.AddCommand;
import gitlite.commands.InitCommand;
import gitlite.storage.Repository;
import org.junit.jupiter.api.*;

import java.nio.file.Files;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;

public class AddCommandTest {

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
    void addStagesFile() throws Exception {

        new InitCommand().execute();

        Files.writeString(
                Paths.get("hello.txt"),
                "Hello GitLite"
        );

        new AddCommand("hello.txt").execute();

        Repository repository = new Repository();

        assertEquals(
                1,
                repository.getIndexEntries().size()
        );

        assertTrue(
                repository.getIndexEntries()
                        .get(0)
                        .startsWith("hello.txt=")
        );
    }
}