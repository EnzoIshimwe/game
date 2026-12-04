import java.util.Objects;
/**
 * Write a description of class Game here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Game
{
    // instance variables - replace the example below with your own
    private String title;
    private Platform platform;
    private Genre genre;
    private AgeRating ageRating;
    private double rating;

    /**
     * Constructor for objects of class Game
     */
    public Game(String title, Genre genre, Platform platform, AgeRating ageRating)
    
    {
        // initialise instance variables
        this.title = title;
        this.genre = genre;
        this.platform = platform;
        this.ageRating = ageRating;
        this.rating = -1.0;
        
    }
    // getters section--------------------------------------------------
    public String getTitle(){return title;}
    public Genre getGenre(){return genre;}
    public Platform getPlatform(){return platform;}
    public AgeRating getAgeRating(){return ageRating;}
    public double getRating(){return rating;} 
    //setters section--------------------------------------------------------
    public void setTitle(String title){this.title = title;}
    public void setGenre(Genre genre){this.genre = genre;}
    public void setPlatform(Platform platform){this.platform = platform;}
    public void setAgeRating(AgeRating ageRating){this.ageRating = ageRating;}
    public void setRating(double Rating){    
        if(rating>= 0.0 && rating<10.0)
        {
            this.rating = rating;
        }else{System.out.println("Rating is invalid, must be between 0.0 and 10.0");}
    }
    //equal method------------------------------------------------------------
     public boolean equals(Object obj)
     {
         if(this == obj){return true;}
         if(!(obj instanceof Game)){return false;}
         Game other = (Game) obj;
         return Objects.equals(title, other.title)
          && platform == other.platform;
     }
     public int hashCode()
         {
             return Objects.hash(title, platform);
         }
     
     //toString method--------------------------------------------------------------
     public String toString(){
        return "title: " + title
        + "Genre: " + genre
        + "Platform: " + platform
        + "Age Rating: " + ageRating
        + "Rating: " + rating + "/10.0";
        }
     
}