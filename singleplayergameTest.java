

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class singleplayergameTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class singleplayergameTest
{
    /**
     * Default constructor for test class singleplayergameTest
     */
    public singleplayergameTest()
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
    public void Sarmad()
    {
        singleplayergame singlepl1 = new singleplayergame("Sarmad", Genre.ACTION, Platform.PC, AgeRating.EVERYONE, true);
    }
}
