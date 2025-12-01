/*
* File: App.java
* Author: Fazekas Laura
* Copyright: 2025, Fazekas Laura
* Group: Szoft II-N
* Date: 2025-12-01
* Github: https://github.com/Lavcsii/
* Licenc: MIT
 */

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {

        initDatabase();
        MovieController controller = new MovieController();
        MovieView view = new MovieView();

        List<Movie> movies = controller.getAllMovies();
        view.displayMovies(movies);
    }

    private static void initDatabase() {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS movies(
                  id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,
                  title VARCHAR(100),
                  director VARCHAR(100),
                  release_year INTEGER,
                  genre VARCHAR(50)
                )
            """);

            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) AS count FROM movies");
            if (rs.next() && rs.getInt("count") == 0) {
                stmt.execute("""
                    INSERT INTO movies (id, title, director, release_year, genre) VALUES
                    (1, 'Macskafogó', 'Ternovszky Béla', 1986, 'Animációs'),
                    (2, 'Pappa Pia', 'Csupó Gábor', 2017, 'Vígjáték'),
                    (3, 'Valami Amerika', 'Herendi Gábor', 2002, 'Vígjáték'),
                    (4, 'A tanú', 'Bacsó Péter', 1969, 'Színmű'),
                    (5, 'Saul fia', 'Nemes Jeles László', 2015, 'Történelmi')
                """);
            }

        } catch (SQLException e) {
            System.err.println("Adatbázis inicializálási hiba: " + e.getMessage());
        }
    }
}