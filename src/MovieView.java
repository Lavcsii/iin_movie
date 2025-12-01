/*
* File: MovieView.java
* Author: Fazekas Laura
* Copyright: 2025, Fazekas Laura
* Group: Szoft II-N
* Date: 2025-12-01
* Github: https://github.com/Lavcsii/
* Licenc: MIT
 */

import java.util.List;

public class MovieView {
    public void displayMovies(List<Movie> movies) {
        System.out.printf("%-4s %-18s %-20s %-4s%n", "Id", "Cím", "Rendező", "Év\n");

        for (Movie m : movies) {
            System.out.printf("%-4s %-20s %-20s %-4d\n", m.getId(), m.getTitle(), m.getDirector(), m.getReleaseYear());
        }
    }

}

