/*
 * Name: Dustin
 * Date: 5/3/2026
 * Assignment: SDC330 Course Project - Week 4
 *
 * This class extends the Game class and represents physical
 * copies of video games. It adds condition and storage location
 * information for physical games.
 */

public class PhysicalGame extends Game {
    private String Condition;
    private String Location;

    public PhysicalGame(String title, String platform, String genre,
    int releaseYear, double price, boolean owned, String condition, String location) {
        this(0, title, platform, genre, releaseYear, price, owned, condition, location);
    }

    public PhysicalGame(int gameID, String title, String platform, String genre,
    int releaseYear, double price, boolean owned, String condition, String location) {
        super(gameID, title, platform, genre, releaseYear, price, owned);
        Condition = condition;
        Location = location;
    }

    public String getCondition() {
        return Condition;
    }

    public void setCondition(String condition) {
        Condition = condition;
    }

    public String getLocation() {
        return Location;
    }

    public void setLocation(String location) {
        Location = location;
    }

    @Override
    public String toString() {
        return
            "Game Type: Physical Game\n" +
            super.toString() +
            "Condition: " + Condition + "\n" +
            "Storage Location: " + Location + "\n";
    }
}