import java.util.Objects;

/**
 * Write a description of class GameSession here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GameSession
{
    // instance variables - replace the example below with your own
    private Game game;
    private double durationSeconds;
    private long StartTime;
    private boolean running;
    private String nameSession;
    private String playtime;
    
    /**
     * Constructor for objects of class GameSession
     */
    public GameSession(Game game, double durationSeconds)
    {
        // initialise instance variables
        this.game = game;
        this.durationSeconds =0.0;
        this.running = false;
        setDurationseconds(durationSeconds);
    }
    public Game getGame(){return game;}
    public void setGame(Game game){this.game = game;}
    public String getNameSession(){return nameSession;}
    public String getPlaytime(){return playtime;}
    public void startSession(){
        if(!running)
        {
            StartTime = System.currentTimeMillis();
            running = true;
        }
    }
    public void stopSession(){
            if(running)
        {
             long endTime = System.currentTimeMillis();
             durationSeconds += (endTime - StartTime) / 1000.0;
             running = false;
        } 
    }
    public boolean isRunning(){return running;}
    public double  getDurationSeconds()
    {
        if (running)
        {
            long currentTime = System.currentTimeMillis();
            return durationSeconds + (currentTime - StartTime) / 1000.0; 
        }
        return durationSeconds;
    }
    public void setDurationseconds(double durationSeconds)
    {
        if (!running && durationSeconds >= 0 && !Double.isInfinite(durationSeconds))
        {
          this.durationSeconds = durationSeconds;  
        }else
            {
                System.out.println("Stop timer");
            }    
    }
    public String playtime(){
         long totalSeconds = (long) getDurationSeconds();
         long hours = totalSeconds / 3600;
         long minutes = (totalSeconds % 3600)/ 60;
         long seconds = totalSeconds % 60;
         String minutesText = ""+ minutes;
         String secondsText = ""+ seconds;
         if(minutes<10){minutesText = "0"+ minutes;}
         if(seconds<10){secondsText = "0"+ seconds;}
         return (hours + ":"+ minutesText+ ":"+ secondsText);     
    
    }
    
    public boolean equals(Object obj)
    {
        if(this == obj){return true;}
        if(!(obj instanceof GameSession)){return false;}
        GameSession other = (GameSession) obj;
        return Objects.equals(game, other.game) && Double.compare(durationSeconds, other.durationSeconds) == 0; 
    }
    public int hashcode(){return Objects.hash(game, durationSeconds);}
    public String toString() { return "Game:" + game.getTitle()+ "Playtime:"+ playtime();}
}
