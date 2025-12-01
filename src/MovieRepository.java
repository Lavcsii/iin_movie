/*
* File: MovieRepository.java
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
import java.util.ArrayList;
import java.util.List;

public class MovieRepository {

    public List<Movie> getAllMovies() {
        List<Movie> movies = new ArrayList<>();
        String sql = "SELECT id, title, director, release_year, genre FROM movies";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Movie movie = new Movie(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("director"),
                        rs.getInt("release_year"),
                        rs.getString("genre")
                );
                movies.add(movie);
            }
        } catch (SQLException e) {
            System.err.println("Hiba az adatbázis lekérdezés közben: " + e.getMessage());
        }

        return movies;
    }
}
