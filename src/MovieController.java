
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