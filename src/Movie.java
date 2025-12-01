/*
* File: Movie.java
* Author: Fazekas Laura
* Copyright: 2025, Fazekas Laura
* Group: Szoft II-N
* Date: 2025-12-01
* Github: https://github.com/Lavcsii/
* Licenc: MIT
 */

public class Movie {
    private int id;
    private String title;
    private String director;
    private int releaseYear;
    private String genre;

    public Movie(int id, String title, String director, int releaseYear, String genre) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.releaseYear = releaseYear;
        this.genre = genre;
    }

    public Movie() {

    }

    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public String getDirector() {
        return director;
    }
    public int getReleaseYear() {
        return releaseYear;
    }
    public String getGenre() {
        return genre;
    }

    public Object getYear() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getYear'");
    }
}
