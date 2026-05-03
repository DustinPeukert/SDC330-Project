/*
 * Name: Dustin
 * Date: 5/3/2026
 * Assignment: SDC330 Course Project - Week 4
 *
 * This class handles database interactions for the Games table.
 * It creates the table and provides methods to add, view, update,
 * delete, and filter games by owned or wishlist status.
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class DatabaseManager {
    public static boolean createTable(Connection conn) {
        String sql =
            "CREATE TABLE IF NOT EXISTS Games (\n"
            + " GameID integer PRIMARY KEY\n"
            + ",Title varchar(50)\n"
            + ",Platform varchar(50)\n"
            + ",Genre varchar(50)\n"
            + ",ReleaseYear integer\n"
            + ",Price real\n"
            + ",Owned integer\n"
            + ",GameType varchar(20)\n"
            + ",Condition varchar(30)\n"
            + ",Location varchar(50)\n"
            + ",Store varchar(50)\n"
            + ",DownloadSize real);";

        System.out.println(sql);

        try {
            Statement stmt = conn.createStatement();
            stmt.execute(sql);
            return true;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public static void addGame(Connection conn, Game game) {
        String sql =
            "INSERT INTO Games(Title, Platform, Genre, ReleaseYear, Price, "
            + "Owned, GameType, Condition, Location, Store, DownloadSize) "
            + "VALUES(?,?,?,?,?,?,?,?,?,?,?)";

        try {
            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, game.getTitle());
            pst.setString(2, game.getPlatform());
            pst.setString(3, game.getGenre());
            pst.setInt(4, game.getReleaseYear());
            pst.setDouble(5, game.getPrice());
            pst.setInt(6, game.isOwned() ? 1 : 0);
            pst.setString(7, getGameType(game));
            pst.setString(8, getCondition(game));
            pst.setString(9, getLocation(game));
            pst.setString(10, getStore(game));
            pst.setDouble(11, getDownloadSize(game));

            pst.executeUpdate();
            System.out.println("Game added successfully.\n");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static ArrayList<Game> getAllGames(Connection conn) {
        String sql = "SELECT * FROM Games";
        return getGamesByQuery(conn, sql);
    }

    public static ArrayList<Game> getOwnedGames(Connection conn) {
        String sql = "SELECT * FROM Games WHERE Owned = 1";
        return getGamesByQuery(conn, sql);
    }

    public static ArrayList<Game> getWishlistGames(Connection conn) {
        String sql = "SELECT * FROM Games WHERE Owned = 0";
        return getGamesByQuery(conn, sql);
    }

    public static void updateGame(Connection conn, int gameID, Game game) {
        String sql =
            "UPDATE Games SET Title=?, Platform=?, Genre=?, ReleaseYear=?, "
            + "Price=?, Owned=?, GameType=?, Condition=?, Location=?, "
            + "Store=?, DownloadSize=? WHERE GameID=?";

        try {
            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, game.getTitle());
            pst.setString(2, game.getPlatform());
            pst.setString(3, game.getGenre());
            pst.setInt(4, game.getReleaseYear());
            pst.setDouble(5, game.getPrice());
            pst.setInt(6, game.isOwned() ? 1 : 0);
            pst.setString(7, getGameType(game));
            pst.setString(8, getCondition(game));
            pst.setString(9, getLocation(game));
            pst.setString(10, getStore(game));
            pst.setDouble(11, getDownloadSize(game));
            pst.setInt(12, gameID);

            pst.executeUpdate();
            System.out.println("Game updated successfully.\n");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void deleteGame(Connection conn, int gameID) {
        String sql = "DELETE FROM Games WHERE GameID=?";

        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, gameID);
            pst.executeUpdate();
            System.out.println("Game deleted successfully.\n");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private static ArrayList<Game> getGamesByQuery(Connection conn, String sql) {
        ArrayList<Game> games = new ArrayList<Game>();

        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                games.add(buildGame(rs));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return games;
    }

    private static Game buildGame(ResultSet rs) throws SQLException {
        String gameType = rs.getString("GameType");

        if (gameType.equals("Physical")) {
            return new PhysicalGame(
                rs.getInt("GameID"),
                rs.getString("Title"),
                rs.getString("Platform"),
                rs.getString("Genre"),
                rs.getInt("ReleaseYear"),
                rs.getDouble("Price"),
                rs.getInt("Owned") == 1,
                rs.getString("Condition"),
                rs.getString("Location")
            );
        } else {
            return new DigitalGame(
                rs.getInt("GameID"),
                rs.getString("Title"),
                rs.getString("Platform"),
                rs.getString("Genre"),
                rs.getInt("ReleaseYear"),
                rs.getDouble("Price"),
                rs.getInt("Owned") == 1,
                rs.getString("Store"),
                rs.getDouble("DownloadSize")
            );
        }
    }

    private static String getGameType(Game game) {
        if (game instanceof PhysicalGame) {
            return "Physical";
        } else {
            return "Digital";
        }
    }

    private static String getCondition(Game game) {
        if (game instanceof PhysicalGame) {
            return ((PhysicalGame) game).getCondition();
        }
        return "";
    }

    private static String getLocation(Game game) {
        if (game instanceof PhysicalGame) {
            return ((PhysicalGame) game).getLocation();
        }
        return "";
    }

    private static String getStore(Game game) {
        if (game instanceof DigitalGame) {
            return ((DigitalGame) game).getStore();
        }
        return "";
    }

    private static double getDownloadSize(Game game) {
        if (game instanceof DigitalGame) {
            return ((DigitalGame) game).getDownloadSize();
        }
        return 0.0;
    }
}