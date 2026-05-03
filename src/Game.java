/*
 * Name: Dustin
 * Date: 5/3/2026
 * Assignment: SDC330 Course Project - Week 4
 *
 * This class is the super class for the video game library program.
 * It stores the basic information that all games will have, including
 * game ID, title, platform, genre, release year, price, and owned status.
 */

public class Game {
    private int GameID;
    private String Title;
    private String Platform;
    private String Genre;
    private int ReleaseYear;
    private double Price;
    private boolean Owned;

    public Game(String title, String platform, String genre,
    int releaseYear, double price, boolean owned) {
        this(0, title, platform, genre, releaseYear, price, owned);
    }

    public Game(int gameID, String title, String platform, String genre,
    int releaseYear, double price, boolean owned) {
        GameID = gameID;
        Title = title;
        Platform = platform;
        Genre = genre;
        ReleaseYear = releaseYear;
        Price = price;
        Owned = owned;
    }

    public int getGameID() {
        return GameID;
    }

    public void setGameID(int gameID) {
        GameID = gameID;
    }

    public String getTitle() {
        return Title;
    }

    public void setTitle(String title) {
        Title = title;
    }

    public String getPlatform() {
        return Platform;
    }

    public void setPlatform(String platform) {
        Platform = platform;
    }

    public String getGenre() {
        return Genre;
    }

    public void setGenre(String genre) {
        Genre = genre;
    }

    public int getReleaseYear() {
        return ReleaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        ReleaseYear = releaseYear;
    }

    public double getPrice() {
        return Price;
    }

    public void setPrice(double price) {
        Price = price;
    }

    public boolean isOwned() {
        return Owned;
    }

    public void setOwned(boolean owned) {
        Owned = owned;
    }

    @Override
    public String toString() {
        return
            "Game ID: " + GameID + "\n" +
            "Title: " + Title + "\n" +
            "Platform: " + Platform + "\n" +
            "Genre: " + Genre + "\n" +
            "Release Year: " + ReleaseYear + "\n" +
            "Price: $" + String.format("%.2f", Price) + "\n" +
            "Status: " + (Owned ? "Owned" : "Wishlist") + "\n";
    }
}