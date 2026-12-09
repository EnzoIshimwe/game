

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class LibraryTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class LibraryTest
{
    /**
     * Default constructor for test class LibraryTest
     */
    public LibraryTest()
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
    public void LibraryTest()
    {
        Library library2 = new Library("Steam","Test");
        Game game2 = new Game("Zelda", Genre.ADVENTURE, Platform.PC, AgeRating.EVERYONE);
        library2.addGame(game2);
        library2.listByAgeRating(AgeRating.EVERYONE);
    }

    @Test
    public void SessionTest()
    {
        Library library3 = new Library("Steam","Test");
        Game game4 = new Game("Mario", Genre.ACTION, Platform.PC, AgeRating.EVERYONE);
        GameSession gameSess2 = new GameSession(game4, 10.2);
    }
}

