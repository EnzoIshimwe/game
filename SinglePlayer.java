
/**
 * Write a description of class SinglePlayer here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SinglePlayer extends Game
{
    // instance variables - replace the example below with your own
    private int storyProgress;

    /**
     * Constructor for objects of class SinglePlayer
     */
    public SinglePlayer(String title, Genre genre, Platform platform, AgeRating ageRating,int storyProgress)
    {
        super(title, genre, platform,ageRating);
        this.storyProgress = storyProgress;
    }
    public int getStoryProgress()
    {
        //getter to return story progress
        return storyProgress;
    }
    
    public void setstoryProgress(int storyProgress)
    {
        // setter to change the story progress
        this.storyProgress = storyProgress;
    }
    public String toString()
    {
        return "story progress: " +  storyProgress + "%";
    }
    //checks if players have the same story progress
    public boolean equals(Object obj)
    {
    SinglePlayer player = (SinglePlayer) obj;  
        if (storyProgress == player.storyProgress)
    {
        return true;
    }
    return false;   
    }
} 