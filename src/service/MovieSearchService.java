package service;

import model.Movie;

import java.util.ArrayList;
import java.util.List;

public class MovieSearchService {
    public List<Movie> searchByFullName(List<Movie> movies, String name) {

        List<Movie> result = new ArrayList<>();

        if (movies == null || name == null) {
            return result;
        }

        for (Movie movie : movies) {

            if (movie.getName().equalsIgnoreCase(name.trim())) {
                result.add(movie);
            }
        }

        return result;
    }

    public List<Movie> searchByPartName(List<Movie> movies, String partName) {

        List<Movie> result = new ArrayList<>();

        if (movies == null || partName == null || partName.trim().isEmpty()) {
            return result;
        }

        for (Movie movie : movies) {

            if (movie.getName().toLowerCase()
                    .contains(partName.trim().toLowerCase())) {

                result.add(movie);
            }
        }

        return result;
    }
}
