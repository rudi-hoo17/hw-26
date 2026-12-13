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

    public Map<String, List<Movie>> createMoviesByDirector(List<Movie> movies) {
        Map<String, List<Movie>> moviesByDirector = new HashMap<>();

        for (Movie movie : movies) {
            String directorName = movie.getDirector().getFullName().toLowerCase();

            if (!moviesByDirector.containsKey(directorName)) {
                moviesByDirector.put(directorName, new ArrayList<>());
            }

            moviesByDirector.get(directorName).add(movie);
        }

        return moviesByDirector;
    }

    public List<Movie> searchByDirector(
            Map<String, List<Movie>> moviesByDirector, String directorName) {

        String searchName = directorName.trim().toLowerCase();

        if (moviesByDirector.containsKey(searchName)) {
            return moviesByDirector.get(searchName);
        }

        return new ArrayList<>();
    }

    public Map<Integer, List<Movie>> createMoviesByYear(List<Movie> movies) {
        Map<Integer, List<Movie>> moviesByYear = new HashMap<>();

        for (Movie movie : movies) {
            int year = movie.getYear();

            if (!moviesByYear.containsKey(year)) {
                moviesByYear.put(year, new ArrayList<>());
            }

            moviesByYear.get(year).add(movie);
        }

        return moviesByYear;
    }

    public List<Movie> searchByYear(
            Map<Integer, List<Movie>> moviesByYear, int year) {

        if (moviesByYear.containsKey(year)) {
            return moviesByYear.get(year);
        }

        return new ArrayList<>();
    }

    public Map<String, List<String>> createActorsAndRoles(List<Movie> movies) {
        Map<String, List<String>> actorsAndRoles = new HashMap<>();

        for (Movie movie : movies) {
            for (Actor actor : movie.getCast()) {

                String actorName = actor.getFullName();
                String role = actor.getRole();

                if (!actorsAndRoles.containsKey(actorName)) {
                    actorsAndRoles.put(actorName, new ArrayList<>());
                }

                if (!actorsAndRoles.get(actorName).contains(role)) {
                    actorsAndRoles.get(actorName).add(role);
                }
            }
        }

        return actorsAndRoles;
    }
}
