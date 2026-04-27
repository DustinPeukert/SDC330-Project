/*
 * Name: Dustin
 * Date: 4/26/2026
 * Assignment: SDC330 Course Project - Week 3
 *
 * Main application class for the Video Game Library and
 * Wishlist Manager. This class provides a terminal-based
 * menu system for user interaction.
*/

import java.util.Scanner;

public class App {
    private static Scanner scanner = new Scanner(System.in);
    private static GameManager gameManager = new GameManager();

    public static void main(String[] args) {
        handleUserInput();
    }

    public static void displayMenu() {
        System.out.println("\nDustin - Video Game Library and Wishlist Manager");
        System.out.println("1. Add Physical Game");
        System.out.println("2. Add Digital Game");
        System.out.println("3. View All Games");
        System.out.println("4. View Wishlist");
        System.out.println("5. Delete Game");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    public static void handleUserInput() {
        int choice = 0;

        while (choice != 6) {
            displayMenu();

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addPhysicalGame();
                    break;

                case 2:
                    addDigitalGame();
                    break;

                case 3:
                    gameManager.viewGames();
                    break;

                case 4:
                    gameManager.viewWishlist();
                    break;

                case 5:
                    deleteGame();
                    break;

                case 6:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    public static void addPhysicalGame() {
        System.out.print("Enter title: ");
        String title = scanner.nextLine();

        System.out.print("Enter platform: ");
        String platform = scanner.nextLine();

        System.out.print("Enter genre: ");
        String genre = scanner.nextLine();

        System.out.print("Enter release year: ");
        int year = scanner.nextInt();

        System.out.print("Enter price: ");
        double price = scanner.nextDouble();

        System.out.print("Is this owned? (true/false): ");
        boolean owned = scanner.nextBoolean();
        scanner.nextLine();

        System.out.print("Enter condition: ");
        String condition = scanner.nextLine();

        System.out.print("Enter storage location: ");
        String location = scanner.nextLine();

        PhysicalGame game = new PhysicalGame(
            title, platform, genre, year, price, owned, condition, location
        );

        gameManager.addGame(game);
    }

    public static void addDigitalGame() {
        System.out.print("Enter title: ");
        String title = scanner.nextLine();

        System.out.print("Enter platform: ");
        String platform = scanner.nextLine();

        System.out.print("Enter genre: ");
        String genre = scanner.nextLine();

        System.out.print("Enter release year: ");
        int year = scanner.nextInt();

        System.out.print("Enter price: ");
        double price = scanner.nextDouble();

        System.out.print("Is this owned? (true/false): ");
        boolean owned = scanner.nextBoolean();
        scanner.nextLine();

        System.out.print("Enter store platform: ");
        String store = scanner.nextLine();

        System.out.print("Enter download size (GB): ");
        double size = scanner.nextDouble();
        scanner.nextLine();

        DigitalGame game = new DigitalGame(
            title, platform, genre, year, price, owned, store, size
        );

        gameManager.addGame(game);
    }

    public static void deleteGame() {
        System.out.print("Enter game number to delete: ");
        int index = scanner.nextInt();
        scanner.nextLine();

        gameManager.deleteGame(index - 1);
    }
}