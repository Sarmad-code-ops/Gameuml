import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;

/**
 * Write a description of class LibraryData here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class LibraryData
{
    public HashMap<String, Integer> gameNames = new HashMap<>();
    
    
    public void gameNames(){
        gameNames.put("Fortnite", 1);
        gameNames.put("Lego", 2);
        gameNames.put("Roblox", 3);
        gameNames.put("Darksouls", 4);
        gameNames.put("CallOfDuty", 5);
    }
    
}