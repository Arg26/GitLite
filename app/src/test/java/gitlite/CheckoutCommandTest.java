package gitlite;

import gitlite.commands.BranchCommand;
import gitlite.commands.CheckoutCommand;
import gitlite.commands.InitCommand;
import gitlite.storage.Repository;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class CheckoutCommandTest {

    @BeforeEach
    void setup() {
        TestUtils.deleteRepository();
    }

    @AfterEach
    void cleanup() {
        TestUtils.deleteRepository();
    }

    @Test
    void checkoutSwitchesBranch() {

        new InitCommand().execute();

        new BranchCommand("feature").execute();

        new CheckoutCommand("feature").execute();

        Repository repository = new Repository();

        assertEquals(
                "feature",
                repository.getCurrentBranch()
        );
    }
}