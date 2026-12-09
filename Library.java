import java.util.ArrayList;
import java.util.*;
import java.util.HashMap;

/**
 * Write a description of class Library here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Library
{
    // instance variables - replace the example below with your own
    private String gameSession;
    private String game;
    private ArrayList<Game>games;
    private HashMap<String, String>sessions;
    /**
     * Constructor for objects of class Library
     */
    public Library(String game,String gameSession)
    { this.game = game;
      this.games = new ArrayList<>();
      this.sessions = new HashMap<>();
      this.gameSession = gameSession;
    
        
    }
    //to add game in the collection of the ArrayList
    public void addGame(Game game){
    games.add(game);
        
    }
    //display all games belonging to a specific genre.
    public void listByGenre(Genre genre){
        for(Game game:games){
            if(game.getGenre().equals(genre)){
                System.out.println(game);
                
            }
        }
    }
    //this method displays game based on their platform.
    public void listByPlatform(Platform platform){
        for(int i= 0; i < games.size(); i++){
            Game game = games.get(i);
            
            if(game.getPlatform().equals(platform)){
            System.out.println(game);
            }
        }
    }
    //
    public void listByAgeRating(AgeRating ageRating){
      for(Game game: games){
          if (game.getAgeRating().equals(ageRating)){
              System.out.println(game);
          }
      }
    }
    
    public void listTopRatedGames(){
         int i = 0;
         while(i < games.size()){
             Game game = games.get(i);
             if(game.getRating() >=7){
                 System.out.println(game);
             }
             i++;
         }
    
    }
    
    public String findGame(String gameName){
        return gameName;  
    }
    
    public void addSession(GameSession gameSession){
        sessions.put(gameSession.getPlaytime(),
                     gameSession.getNameSession());
    
    }
    
    public void printSessionLog(){
        for(String sessionName : sessions.keySet()){
            System.out.println(sessionName + ":" + sessions.get(sessionName));
            
        }
    }
    
    public void listAllGames(){
        for(Game game: games) {
           System.out.println(game); 
        }
    }
}
 
