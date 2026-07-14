package gitlite;

import gitlite.commands.InitCommand;
import org.junit.jupiter.api.*;

import java.nio.file.Files;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;

public class InitCommandTest {

    @BeforeEach
    void setup() {
        TestUtils.deleteRepository();
    }

    @AfterEach
    void cleanup() {
        TestUtils.deleteRepository();
    }

    @Test
    void initCreatesRepository() {

        new InitCommand().execute();

        assertTrue(Files.exists(Paths.get(".gitlite")));
        assertTrue(Files.exists(Paths.get(".gitlite/objects")));
        assertTrue(Files.exists(Paths.get(".gitlite/refs")));
        assertTrue(Files.exists(Paths.get(".gitlite/commits")));
        assertTrue(Files.exists(Paths.get(".gitlite/HEAD")));
        assertTrue(Files.exists(Paths.get(".gitlite/index")));
    }
}