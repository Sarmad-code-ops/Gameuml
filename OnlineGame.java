public class OnlineGame extends Multiplayergame {
    private String serverRegion;

    public OnlineGame(String title, Genre genre, Platform platform, AgeRating ageRating, String serverRegion) {
        super(title, genre, platform, ageRating, 100);
        this.serverRegion = serverRegion;
    }

    public String getDetails() {
        return super.getDetails() + " | Server: " + serverRegion;
    }

    public void setServerRegion(String serverRegion) {
        this.serverRegion = serverRegion;
    }

    public String toString() {
        return super.toString() +"Server Region: " + serverRegion;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        OnlineGame other = (OnlineGame) obj;
        return super.equals(obj) &&
        serverRegion.equals(other.serverRegion);
    }

}