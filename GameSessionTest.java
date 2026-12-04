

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
    public void testGamSessionTimer()
    {
         Game game5 = new Game("Fornite", Genre.ACTION, Platform.PC, AgeRating.EVERYONE_10_PLUS);
         GameSession session = new GameSession(game5, 3997.0);
         assertEquals(game5, session.getGame());
         assertEquals("1:06:37", session.playtime());
         session.startSession();
         assertTrue(session.isRunning());
         session.stopSession();
         assertFalse(session.isRunning());
         double timeAfterFirstStop = session.getDurationSeconds();
         assertTrue(timeAfterFirstStop >= 3997.0);
         session.startSession();
         assertTrue(session.isRunning());
         session.stopSession();
         assertFalse(session.isRunning());
         assertTrue(session.getDurationSeconds() >=timeAfterFirstStop); 
    }
}