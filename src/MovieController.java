/*
* File: MovieController.java
* Author: Fazekas Laura
* Copyright: 2025, Fazekas Laura
* Group: Szoft II-N
* Date: 2025-12-01
* Github: https://github.com/Lavcsii/
* Licenc: MIT
 */

import java.util.List;

public class MovieController {
    private final MovieRepository movieRepository;

    public MovieController() {
        this.movieRepository = new MovieRepository();
    }

    public List<Movie> getAllMovies() {
        return movieRepository.getAllMovies();
    }
}