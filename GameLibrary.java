import java.util.ArrayList;
/**
 * The collection of games and game sessions.
 *
 * @author Game Library team
 * @version Programming I final project
 */

public class GameLibrary {
    private String name;
    private ArrayList<Game> games;
    private ArrayList<GameSession> sessions;

    public GameLibrary(String name) {
        this.name = name;
        games = new ArrayList<Game>();
        sessions = new ArrayList<GameSession>();
    }

    public String getName() {
        return name;
    }

    public void addGame(Game game) {
        games.add(game);
    }

    public void addSession(GameSession session) {
        sessions.add(session);
    }

    public ArrayList<Game> listGames() {
        return games;
    }

    public ArrayList<GameSession> getSessions() {
        return sessions;
    }

    public ArrayList<Game> findByGenre(Genre genre) {
        ArrayList<Game> result = new ArrayList<Game>();
        for (Game g : games) {
            if (g.getGenre() == genre) {
                result.add(g);
            }
        }
        return result;
    }

    public ArrayList<Game> getTopRated() {
        ArrayList<Game> copy = new ArrayList<Game>(games);
        ArrayList<Game> sorted = new ArrayList<Game>();

        while (!copy.isEmpty()) {
            Game best = copy.get(0);
            for (Game g : copy) {
                if (g.getRating() > best.getRating()) {
                    best = g;
                }
            }
            sorted.add(best);
            copy.remove(best);
        }

        return sorted;
    }
}

