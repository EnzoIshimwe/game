

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Classe-test GameTest.
 *
 * @author  (votre nom)
 * @version (un numéro de version ou une date)
 *
 * Les classes-test sont documentées ici :
 * http://junit.sourceforge.net/javadoc/junit/framework/TestCase.html
 * et sont basées sur le document Š 2002 Robert A. Ballance intitulé
 * "JUnit: Unit Testing Framework".
 *
 * Les objets Test (et TestSuite) sont associés aux classes à tester
 * par la simple relation yyyTest (e.g. qu'un Test de la classe Name.java
 * se nommera NameTest.java); les deux se retrouvent dans le męme paquetage.
 * Les "engagements" (anglais : "fixture") forment un ensemble de conditions
 * qui sont vraies pour chaque méthode Test à exécuter.  Il peut y avoir
 * plus d'une méthode Test dans une classe Test; leur ensemble forme un
 * objet TestSuite.
 * BlueJ découvrira automatiquement (par introspection) les méthodes
 * Test de votre classe Test et générera la TestSuite conséquente.
 * Chaque appel d'une méthode Test sera précédé d'un appel de setUp(),
 * qui réalise les engagements, et suivi d'un appel à tearDown(), qui les
 * détruit.
 */
public class GameTest
{
    // Définissez ici les variables d'instance nécessaires à vos engagements;
    // Vous pouvez également les saisir automatiquement du présentoir
    // à l'aide du menu contextuel "Présentoir --> Engagements".
    // Notez cependant que ce dernier ne peut saisir les objets primitifs
    // du présentoir (les objets sans constructeur, comme int, float, etc.).

    /**
     * Constructeur de la classe-test GameTest
     */
        public GameTest()
    {
        
    }
    
    
    /**
     * Met en place les engagements.
     *
     * Méthode appelée avant chaque appel de méthode de test.
     */
    @BeforeEach
    public void setUp() // throws java.lang.Exception
    {
        // Initialisez ici vos engagements
      
    }

    /**
     * Supprime les engagements
     *
     * Méthode appelée après chaque appel de méthode de test.
     */
    @AfterEach
    public void tearDown() // throws java.lang.Exception
    {
        //Libérez ici les ressources engagées par setUp()
    }
    //---------------------------------------------------------------------------------------------
    @Test
    public void gameTestConstructor()
    {
        Game game = new Game("Minecraft",Genre.ADVENTURE, Platform.PC, AgeRating.EVERYONE_10_PLUS);
        assertEquals("Minecraft", game.getTitle());
        assertEquals(Genre.ADVENTURE, game.getGenre());
        assertEquals(Platform.PC, game.getPlatform());
        assertEquals(AgeRating.EVERYONE_10_PLUS, game.getAgeRating());
        
    }
    //---------------------------------------------------------------------------------------------
    @Test
    public void TestOnDifferentPlatform()
        {
           Game game1 = new Game("Minecraft",Genre.ADVENTURE, Platform.PC, AgeRating.EVERYONE_10_PLUS);
           Game game2 = new Game("Minecraft",Genre.ADVENTURE, Platform.XBOX, AgeRating.EVERYONE_10_PLUS);
           assertNotEquals(game1, game2);
        }    

    @Test
    public void TestEquals()
    {
        Game game1 = new Game("Roblox", Genre.ADVENTURE, Platform.PC, AgeRating.EVERYONE_10_PLUS);
        Game game2 = new Game("Roblox", Genre.ADVENTURE, Platform.PC, AgeRating.EVERYONE_10_PLUS);
        Game game3 = new Game("Roblox", Genre.ADVENTURE, Platform.PLAYSTATION, AgeRating.EVERYONE_10_PLUS);
        Game game4 = new Game("Fortnite", Genre.ACTION, Platform.PC, AgeRating.TEEN);
        assertEquals(true, game1.equals(game2));
        assertEquals(false, game1.equals(game3));
        assertEquals(false, game1.equals(game4));
        assertEquals(true, game1.equals(game1));
        assertEquals(false, game1.equals(null));
    }
}
    
