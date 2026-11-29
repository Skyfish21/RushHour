package hu.szte.rushhour.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * A játékosok győzelmeinek kezeléséért felelős.
 */
public class ScoreService {

    /**
     * Az SQLite adatbázis elérési útja.
     */
    private static final String DATABASE_URL =
            "jdbc:sqlite:rushhour.db";

    /**
     * Győzelem hozzáadása egy játékoshoz.
     *
     * @param playerName játékos neve
     */
    public void addWin(String playerName) {

        try (
                Connection connection =
                        DriverManager.getConnection(
                                DATABASE_URL
                        )
        ) {

            PreparedStatement selectStatement =
                    connection.prepareStatement(
                            "SELECT wins FROM players WHERE name = ?"
                    );

            selectStatement.setString(
                    1,
                    playerName
            );

            ResultSet resultSet =
                    selectStatement.executeQuery();

            if (resultSet.next()) {

                PreparedStatement updateStatement =
                        connection.prepareStatement(
                                "UPDATE players "
                                        + "SET wins = wins + 1 "
                                        + "WHERE name = ?"
                        );

                updateStatement.setString(
                        1,
                        playerName
                );

                updateStatement.executeUpdate();

            } else {

                PreparedStatement insertStatement =
                        connection.prepareStatement(
                                "INSERT INTO players(name, wins) "
                                        + "VALUES(?, 1)"
                        );

                insertStatement.setString(
                        1,
                        playerName
                );

                insertStatement.executeUpdate();
            }

        } catch (SQLException e) {

            System.out.println(
                    "Hiba a pontszam mentes soran: "
                            + e.getMessage()
            );
        }
    }

    /**
     * High score tábla kiírása.
     */
    public void showHighScores() {

        try (
                Connection connection =
                        DriverManager.getConnection(
                                DATABASE_URL
                        );

                PreparedStatement statement =
                        connection.prepareStatement(
                                "SELECT * "
                                        + "FROM players "
                                        + "ORDER BY wins DESC"
                        )
        ) {

            ResultSet resultSet =
                    statement.executeQuery();

            System.out.println();
            System.out.println("=== HIGH SCORE ===");

            while (resultSet.next()) {

                String name =
                        resultSet.getString("name");

                int wins =
                        resultSet.getInt("wins");

                System.out.println(
                        name
                                + " - "
                                + wins
                                + " gyozelem"
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Hiba a high score lekerdezes soran: "
                            + e.getMessage()
            );
        }
    }
}
