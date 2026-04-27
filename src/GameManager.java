/*
 * Name: Dustin
 * Date: 4/26/2026
 * Assignment: SDC330 Course Project - Week 3
 *
 * This class manages the game collection for the program.
 * It stores all games in an ArrayList and handles adding,
 * viewing, updating, deleting, and viewing wishlist games.
*/

import java.util.ArrayList;

public class GameManager {
    private ArrayList<Game> Games;

    public GameManager() {
        Games = new ArrayList<Game>();
    }

    public void addGame(Game game) {
        Games.add(game);
        System.out.println("Game added successfully.\n");
    }

    public void viewGames() {
        if (Games.isEmpty()) {
            System.out.println("No games in library.\n");
            return;
        }

        for (int i = 0; i < Games.size(); i++) {
            System.out.println("Game #" + (i + 1));
            System.out.println(Games.get(i));
        }
    }

    public void updateGame(int index, Game updatedGame) {
        if (index >= 0 && index < Games.size()) {
            Games.set(index, updatedGame);
            System.out.println("Game updated successfully.\n");
        } else {
            System.out.println("Invalid game selection.\n");
        }
    }

    public void deleteGame(int index) {
        if (index >= 0 && index < Games.size()) {
            Games.remove(index);
            System.out.println("Game deleted successfully.\n");
        } else {
            System.out.println("Invalid game selection.\n");
        }
    }

    public void viewWishlist() {
        boolean foundWishlist = false;

        for (Game game : Games) {
            if (!game.isOwned()) {
                System.out.println(game);
                foundWishlist = true;
            }
        }

        if (!foundWishlist) {
            System.out.println("No games currently in wishlist.\n");
        }
    }
}