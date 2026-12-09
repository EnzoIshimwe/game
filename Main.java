import java.util.Scanner;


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
        Scanner scanner = new Scanner(System.in);
        Library library = new Library("My Steam library", "Steam");
       
        library.addGame(new Game
        ("Minecraft",Genre.ADVENTURE, Platform.PC, AgeRating.EVERYONE_10_PLUS));
        library.addGame(new Game
        ("Fornite",Genre.ACTION, Platform.PC, AgeRating.TEEN));
        library.addGame(new Game
        ("FC27",Genre.SPORTS, Platform.PLAYSTATION, AgeRating.EVERYONE));
        library.addGame(new Game
        ("GT6",Genre.ACTION, Platform.XBOX, AgeRating.MATURE));
        library.addGame(new Game
        ("ZELDA",Genre.ADVENTURE, Platform.NINTENDO, AgeRating.EVERYONE));
        library.addGame(new Game
        ("Resident Evil",Genre.HORROR, Platform.PC, AgeRating.MATURE));
        
        library.listAllGames();
            
            String choice = "";
            while (!choice.equals("0")) {
            
            System.out.println("-----------------Steam Library--------------------");
            System.out.println("1. list of game");
            System.out.println("2.search by genre");
            System.out.println("3.search by platform");       
            System.out.println("4.search by age rating");
            System.out.println("5.search by Rating");
            System.out.println("0. exit the library");
            System.out.println("Enter your choice:");
            System.out.println("---------------------------------------------------");
            
            choice = scanner.nextLine();
            
            if(choice.equals("1"))
            {
                library.listAllGames();
                
                System.out.println("enter to return to the main Steam library:");
                scanner.nextLine();
            
            }
            else if(choice.equals("2")){
                System.out.println("Genre:");
                
                for (Genre genre :Genre.values())
                {
                 System.out.println(genre);
                }
                System.out.print("Enter a genre: ");
                String input = scanner.nextLine().trim();
                 for (Genre genre : Genre.values()) {
                        if (genre.name().equalsIgnoreCase(input)) {
                            library.listByGenre(genre);
                    }
                }
                 
            }else if(choice.equals("3")){
                System.out.println("Platform:");
                
                for (Platform platform :Platform.values())
                {
                 System.out.println(platform);
                }
                System.out.print("Enter a platform: ");
                String input = scanner.nextLine().trim();
                 for (Platform platform : Platform.values()) {
                        if (platform.name().equalsIgnoreCase(input)) {
                            library.listByPlatform(platform);
                    }
                }
               
        }
        else if(choice.equals("4")){
                System.out.println("Age rating:");
                
                for (AgeRating ageRating :AgeRating.values())
                {
                 System.out.println(ageRating);
                }
                System.out.print("Enter a age rating: ");
                String input = scanner.nextLine().trim();
                 for (AgeRating ageRating : AgeRating.values()) {
                        if (ageRating.name().equalsIgnoreCase(input)) {
                            library.listByAgeRating(ageRating);
                    }
                }
        }
        else if(choice.equals("5"))
        {
            library.listTopRatedGames();
        }
        else if ( choice.equals("0"))
        {
            System.out.println("bye bye");
        }
    }
}


}