

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class multiplayergameTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class MultiplayergameTest
{
    /**
     * Default constructor for test class multiplayergameTest
     */
    public MultiplayergameTest()
    
    {
    }

    /**
     * Sets up the test fixture.
     *
     * Called before every test case method.
     */
    @BeforeEach
    public void setUp()
    {
    }

    /**
     * Tears down the test fixture.
     *
     * Called after every test case method.
     */
    @AfterEach
    public void tearDown()
    {
    }

    @Test
    public void Ratul()
    {
        Multiplayergame multipla1 = new Multiplayergame("Ratul", Genre.ACTION, Platform.PC, AgeRating.EVERYONE, 90);
        GameLibrary gameLibr1 = new GameLibrary("OnlineGame");
        GameSession gameSess1 = new GameSession(gameLibr1, "Ratul", "12:00", 60);
    }
}
