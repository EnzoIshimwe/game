
/**
 * Write a description of class Online here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Online extends Game
{
    // instance variables - replace the example below with your own
    private String serverName;

     /**
     * Constructor for objects of class Online
     */
    
    public Online(String title, Genre genre, Platform platform, AgeRating ageRating,String serverName)
    
    {
        super(title, genre, platform,ageRating);
        this.serverName = serverName;
    }
     public String getServerName()
    {
        return serverName;
    
    }
     public void setServerName(String serverName)
    {
        this.serverName = serverName;
    }

    // Returns the server name as string
    public String toString()
    {
        return "Server name: " + serverName;
    }
     public boolean equals(Object obj)
    {
        if (obj instanceof Online)
    {
        Online game = (Online) obj;
        
        return serverName.equals(game.serverName);
    }
    return false;   
    }
} 