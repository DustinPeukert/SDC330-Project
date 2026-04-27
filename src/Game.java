/*
 * Name: Dustin
 * Date: 4/26/2026
 * Assignment: SDC330 Course Project - Week 3
 *
 * This class is the super class for the video game library program.
 * It stores the basic information that all games will have, including
 * title, platform, genre, release year, price, and owned status.
*/

public class Game {
    private String Title;
    private String Platform;
    private String Genre;
    private int ReleaseYear;
    private double Price;
    private boolean Owned;

    public Game(String title, String platform, String genre,
    int releaseYear, double price, boolean owned) {
        Title = title;
        Platform = platform;
        Genre = genre;
        ReleaseYear = releaseYear;
        Price = price;
        Owned = owned;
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
            "Title: " + Title + "\n" +
            "Platform: " + Platform + "\n" +
            "Genre: " + Genre + "\n" +
            "Release Year: " + ReleaseYear + "\n" +
            "Price: $" + String.format("%.2f", Price) + "\n" +
            "Status: " + (Owned ? "Owned" : "Wishlist") + "\n";
    }
}