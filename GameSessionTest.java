

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class GameSessionTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class GameSessionTest
{
    /**
     * Default constructor for test class GameSessionTest
     */
    public GameSessionTest()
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
    public void TestGamesSession1()
    {
        GameLibrary gameLibr1 = new GameLibrary("MyGames");
        Game game1 = new Game("Fortnite", Genre.ACTION, Platform.PC, AgeRating.TEEN);
        gameLibr1.addGame(game1);
        GameSession gameSess1 = new GameSession(gameLibr1, "Fortnite", "13:00", 50);
    }
}
