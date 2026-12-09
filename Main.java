
/**
 * Décrivez votre classe Main ici.
 *
 * @author (votre nom)
 * @version (un numéro de version ou une date)
 */
public class Main
{
    public static void main(String[] args)
    {
        Library library = new Library("My Steam library");
        library.addGame(new Game
        ("Minecraft",Genre.ADVENTURE, Platform.PC, AgeRating.EVERYONE_10_PLUS));
        library.addGame(new Game
        ("Fornite",Genre.ACTION, Platform.PC, AgeRating.TEEN));
        library.addGame(new Game
        ("FC27",Genre.SPORTS, Platform.PLAYSTATION, AgeRating.EVERYONE));
        library.addGame(new Game
        ("GT6",Genre.ADVENTURE, Platform.XBOX, AgeRating.MATURE));
        library.addGame(new Game
        ("ZELDA",Genre.ADVENTURE, Platform.NINTENDO, AgeRating.EVERYONE));
        library.addGame(new Game
        ("Resident Evil",Genre.ADVENTURE, Platform.PC, AgeRating.MATURE));
        
        library.listAllGames();
    }
}