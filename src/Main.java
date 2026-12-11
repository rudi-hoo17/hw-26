
import model.Movie;
import model.MoviesData;
import util.JsonReader;

public class Main {

    public static void main(String[] args) {

        JsonReader jsonReader = new JsonReader();

        MoviesData moviesData = jsonReader.readMovies("data/movies.json");

        if (moviesData != null) {

            System.out.println("JSON file loaded successfully!");
            System.out.println("Number of movies: " +
                    moviesData.getMovies().size());

            for (Movie movie : moviesData.getMovies()) {
                System.out.println(movie.getName());
            }
        }
    }
}
