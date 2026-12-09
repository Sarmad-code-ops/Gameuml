import java.util.ArrayList;

/**
 * Write a description of class GameSession here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GameSession
{
    private Game game;
    private String startTime;
    private int minutesPlayed;

    public GameSession(GameLibrary library, String gameName, String startTime, int minutesPlayed)
    {
        game = null;

        for (Game g : library.listGames())
        {
            if (g.getTitle().equalsIgnoreCase(gameName))
            {
                game = g;
                break;
            }
        }

        this.startTime = startTime;
        this.minutesPlayed = minutesPlayed;
    }

    public String getGameTitle()
    {
        if (game == null)
        {
         return "Game not found";
        }

        return game.getTitle();
    }

    public Game getGame()
    {
        return game;
    }

    public String getStartTime()
    {
        return startTime;
    }

    public int getMinutesPlayed()
    {
        return minutesPlayed;
    }

    public void setStartTime(String startTime)
    {
        this.startTime = startTime;
    }

    public void setMinutesPlayed(int minutesPlayed)
    {
        this.minutesPlayed = minutesPlayed;
    }

    public boolean isValid()
    {
        return game != null;
    }

    public String toString()
    {
        if (game == null)
        {
            return "Game not found!";
        }

        return game.getTitle() +
        " - Started: " +
        startTime +
        " - Played: " +
        minutesPlayed +
        " mins";
    }

    public boolean equals(GameSession other)
    {
        if (game == null || other == null || other.game == null)
        {
            return false;
        }

        return game.equals(other.game);
    }

}