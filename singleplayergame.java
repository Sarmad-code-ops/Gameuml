/**
 * Write a description of class singleplayergame here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class singleplayergame extends Game
{
    private boolean hasCampaign;

    public singleplayergame(String title, Genre genre,Platform platform, AgeRating agerating, boolean hasCampaign) {
        super(title,genre,platform,agerating);
        this.hasCampaign = hasCampaign;
    }

    public String getDetails() {
        return super.getDetails() + " | Campaign: " + hasCampaign;
    }
    public String toString() {
        return super.toString() + "Campaign:" +hasCampaign;
    }
    public void setHasCampaign(boolean hasCampaign){
            this.hasCampaign = hasCampaign;
    }
    public boolean equals(Object object) {
        if (!super.equals(object)) {
            return false;
        }
        return true;
    }
}