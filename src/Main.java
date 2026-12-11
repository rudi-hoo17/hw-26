import model.Movie;
import model.MoviesData;
import service.MovieSearchService;
import service.MovieService;
import util.JsonReader;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        JsonReader jsonReader = new JsonReader();

        MoviesData moviesData = jsonReader.readMovies("data/movies.json");

        if (moviesData != null) {

            System.out.println("JSON file loaded successfully!");
            System.out.println("Number of movies: "
                    + moviesData.getMovies().size());

            MovieService movieService = new MovieService();
            MovieSearchService searchService = new MovieSearchService();

            System.out.println("\n========== ALL MOVIES ==========");

            movieService.printMovies(moviesData.getMovies());

            System.out.println("\n========== FULL NAME SEARCH ==========");

            List<Movie> fullResult = searchService.searchByFullName(
                    moviesData.getMovies(),
                    "Good omens"
            );

            movieService.printMovies(fullResult);

            System.out.println("\n========== PARTIAL NAME SEARCH ==========");

            List<Movie> partResult = searchService.searchByPartName(
                    moviesData.getMovies(),
                    "Hobbit"
            );

            movieService.printMovies(partResult);
        }
    }
}
