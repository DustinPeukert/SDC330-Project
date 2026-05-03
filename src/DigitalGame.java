/*
 * Name: Dustin
 * Date: 5/3/2026
 * Assignment: SDC330 Course Project - Week 4
 *
 * This class extends the Game class and represents digital
 * copies of video games. It adds store platform and download
 * size information for digital games.
 */

public class DigitalGame extends Game {
    private String Store;
    private double DownloadSize;

    public DigitalGame(String title, String platform, String genre,
    int releaseYear, double price, boolean owned, String store,
    double downloadSize) {
        super(title, platform, genre, releaseYear, price, owned);
        Store = store;
        DownloadSize = downloadSize;
    }

    public DigitalGame(int gameID, String title, String platform, String genre,
    int releaseYear, double price, boolean owned, String store,
    double downloadSize) {
        super(gameID, title, platform, genre, releaseYear, price, owned);
        Store = store;
        DownloadSize = downloadSize;
    }

    public String getStore() {
        return Store;
    }

    public void setStore(String store) {
        Store = store;
    }

    public double getDownloadSize() {
        return DownloadSize;
    }

    public void setDownloadSize(double downloadSize) {
        DownloadSize = downloadSize;
    }

    @Override
    public String toString() {
        return
            "Game Type: Digital Game\n" +
            super.toString() +
            "Store Platform: " + Store + "\n" +
            "Download Size: " + DownloadSize + " GB\n";
    }
}