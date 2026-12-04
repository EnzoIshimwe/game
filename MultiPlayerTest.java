

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class MultiPlayerTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class MultiPlayerTest
{
    /**
     * Default constructor for test class MultiPlayerTest
     */
    public MultiPlayerTest()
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
    public void MultiplayerTest(String title, Genre genre, Platform platform, AgeRating ageRating, int playerCount)
    {
        MultiPlayer multiPla1 = new MultiPlayer("Minecraft",Genre.ADVENTURE, Platform.PC, AgeRating.EVERYONE_10_PLUS, 5);
        assertEquals(5, multiPla1.getPlayerCount());
    }
}
