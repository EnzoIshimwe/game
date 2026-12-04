

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class SinglePlayerTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class SinglePlayerTest
{
    /**
     * Default constructor for test class SinglePlayerTest
     */
    public SinglePlayerTest()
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
    public void testStoryProgress(String title, Genre genre, Platform platform,
                   AgeRating ageRating,int storyProgress)
    {
        SinglePlayer singlePl1 = new SinglePlayer("Elden Ring",Genre.ADVENTURE, Platform.PC, AgeRating.EVERYONE_10_PLUS, 50);
        singlePl1.getStoryProgress();
    }
}
