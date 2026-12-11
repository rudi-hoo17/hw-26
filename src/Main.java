import model.MoviesData;
import service.MovieService;
import util.JsonReader;

public class Main {

    public static void main(String[] args) {

        JsonReader jsonReader = new JsonReader();

        MoviesData moviesData = jsonReader.readMovies("data/movies.json");

        if (moviesData != null) {

            System.out.println("JSON file loaded successfully!");
            System.out.println();

            MovieService movieService = new MovieService();

            movieService.printMovies(moviesData.getMovies());
        }
    }
}
