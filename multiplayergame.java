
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
    public void setMaxPlayers(int maxPlayers) {
        this.maxPlayers = maxPlayers;
    }
    public String toString(){
        return super.toString() + " max players" +maxPlayers;
    }
    public boolean equals(Object object){
        if(!super.equals(object)){
            return true;
        }else{
            return false;
        }
        
    }
}