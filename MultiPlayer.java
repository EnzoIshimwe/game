
/**
 * Write a description of class MultiPlayer here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MultiPlayer extends Game
{
    // instance variables - replace the example below with your own
    private int playerCount;

    /**
     * Constructor for objects of class MultiPlayer
     */
    public MultiPlayer(int playerCount)
    {
        this.playerCount = playerCount;
    }
    public int getPlayerCount()
    {
        //getter to return story progress
        return playerCount;
    }
    
    public void setPlayerCount(int maxPlayer)
    {
        // setter to change the story progress
        this.playerCount = playerCount;
    }
    public String toString()
    {
        return "Player count: " +  playerCount;
    }
}