package hu.szte.rushhour.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Az SQLite adatbázis kezeléséért felelős osztály.
 */
public class DatabaseManager {

    /**
     * Az adatbázis elérési útja.
     */
    private static final String DATABASE_URL =
            "jdbc:sqlite:rushhour.db";

    /**
     * Adatbázis inicializálása.
     */
    public void initializeDatabase() {

        try (
                Connection connection =
                        DriverManager.getConnection(
                                DATABASE_URL
                        );

                Statement statement =
                        connection.createStatement()
        ) {

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS players(
                        name TEXT PRIMARY KEY,
                        wins INTEGER NOT NULL
                    )
                    """);

        } catch (SQLException e) {

            System.out.println(
                    "Adatbazis hiba: "
                            + e.getMessage()
            );
        }
    }
}
