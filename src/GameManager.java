/*
 * Name: Dustin
 * Date: 5/3/2026
 * Assignment: SDC330 Course Project - Week 4
 *
 * This class manages game actions for the program by calling
 * the DatabaseManager methods.
 */

import java.sql.Connection;
import java.util.ArrayList;

public class GameManager {
    private Connection Conn;

    public GameManager(Connection conn) {
        Conn = conn;
    }

    public void addGame(Game game) {
        DatabaseManager.addGame(Conn, game);
    }

    public void viewGames() {
        printGames(DatabaseManager.getOwnedGames(Conn), "Owned Games");
    }

    public void viewWishlist() {
        printGames(DatabaseManager.getWishlistGames(Conn), "Wishlist Games");
    }

    public void viewAllGames() {
        printGames(DatabaseManager.getAllGames(Conn), "All Games");
    }

    public void updateGame(int gameID, Game updatedGame) {
        DatabaseManager.updateGame(Conn, gameID, updatedGame);
    }

    public void deleteGame(int gameID) {
        DatabaseManager.deleteGame(Conn, gameID);
    }

    private void printGames(ArrayList<Game> games, String title) {
        System.out.println("\n" + title + "\n");

        if (games.isEmpty()) {
            System.out.println("No games found.\n");
            return;
        }

        for (Game game : games) {
            System.out.println(game);
            System.out.println("--------------------------------");
        }
    }
}