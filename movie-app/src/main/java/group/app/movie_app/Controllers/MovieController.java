package group.app.movie_app.Controllers;

import group.app.movie_app.Models.Movie;
import group.app.movie_app.Repositories.MovieRepository;
import group.app.movie_app.Services.MovieService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/movies")
public class MovieController {
    public final MovieRepository movieRepository;

    public MovieController(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @PostMapping
    public Movie createMovie(@RequestBody Movie movie){
        return movie;
    }

    @GetMapping
    public List<Movie> getMovies() {
        return movieRepository.findAll();
    }

/*
    @GetMapping
    public ResponseEntity<?> getAllMovies() {
        List<Movie> allMovies = movieRepository.findAll();
        return new ResponseEntity<>(allMovies, HttpStatus.OK); // 200
    }
*/
}
