
/**
 * Write a description of class multiplayergame here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class multiplayergame extends Game
{
    // instance variables - replace the example below with your own
    private int maxPlayers;

    /**
     * Constructor for objects of class multiplayergame
     */
    public multiplayergame(String title, Genre genre,Platform platform, AgeRating ageRating, int maxPlayers)
    {
        // initialise instance variables
        super(title,genre,platform,ageRating);
        this.maxPlayers = maxPlayers;
        
        
        
        
    }

    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    public String getDetails()
    {
        // put your code here
        return super.getDetails()+" Max players" + maxPlayers;
    }
    
}