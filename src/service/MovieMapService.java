package service;

import model.Actor;
import model.Movie;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MovieMapService {
    public Map<String, List<Movie>> createMoviesByActor(List<Movie> movies) {
        Map<String, List<Movie>> moviesByActor = new HashMap<>();

        for (Movie movie : movies) {
            for (Actor actor : movie.getCast()) {

                String actorName = actor.getFullName().toLowerCase();

                if (!moviesByActor.containsKey(actorName)) {
                    moviesByActor.put(actorName, new ArrayList<>());
                }

                moviesByActor.get(actorName).add(movie);
            }
        }

        return moviesByActor;
    }

    public List<Movie> searchByActor(Map<String, List<Movie>> moviesByActor, String actorName) {
        String searchName = actorName.trim().toLowerCase();

        if (moviesByActor.containsKey(searchName)) {
            return moviesByActor.get(searchName);
        }

        return new ArrayList<>();
    }
}
