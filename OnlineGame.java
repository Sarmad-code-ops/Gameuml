public class OnlineGame extends multiplayergame {
    private String serverRegion;

    public OnlineGame(String title, Genre genre, Platform platform, AgeRating ageRating, String serverRegion) {
        super(title, genre, platform, ageRating, 100);
        this.serverRegion = serverRegion;
    }

    public String getDetails() {
        return super.getDetails() + " | Server: " + serverRegion;
    }
}