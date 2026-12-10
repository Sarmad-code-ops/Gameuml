import java.util.ArrayList;
/**
 * Holds the sample games used to fill the library.
 *
 * @author Game Library team
 * @version Programming I final project
 */

public class LibraryData {
    
    public static ArrayList<Game> getSampleGames() {
        ArrayList<Game> list = new ArrayList<Game>();
        
        
        list.add(new Singleplayergame("Elden Ring", Genre.RPG, Platform.PC, AgeRating.MATURE, true));
        list.add(new Singleplayergame("ROBLOX", Genre.ACTION, Platform.PC, AgeRating.MATURE, true));
        list.add(new Multiplayergame("Mario Kart", Genre.ACTION, Platform.PC, AgeRating.EVERYONE, 4));
        list.add(new OnlineGame("Fortnite", Genre.ACTION, Platform.PC, AgeRating.TEEN, "CANADA"));
        list.add(new OnlineGame("Call of Duty", Genre.ACTION, Platform.PC, AgeRating.MATURE, "CANADA"));
        
        return list;
    }
}

