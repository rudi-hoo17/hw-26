package service;

import model.Actor;
import model.Movie;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MovieService {
    public void printMovies(List<Movie> movies) {

        if (movies == null || movies.isEmpty()) {
            System.out.println("No movies found.");
            return;
        }

        for (Movie movie : movies) {
            printMovie(movie);
        }
    }

    public void printMovie(Movie movie) {

        System.out.println("------------------------------------------");
        System.out.println("Movie: " + movie.getName());
        System.out.println("Year: " + movie.getYear());
        System.out.println("Description: " + movie.getDescription());
        System.out.println("Director: " + movie.getDirector().getFullName());

        System.out.println("Cast:");

        for (Actor actor : movie.getCast()) {
            System.out.println("  " + actor.getFullName()
                    + " - " + actor.getRole());
        }

        System.out.println("------------------------------------------");
    }

    public void printActorMovies(List<Movie> movies, String actorName) {

        if (movies == null || movies.isEmpty()) {
            System.out.println("No movies found for this actor.");
            return;
        }

        System.out.println("\nMovies and roles of " + actorName + ":");

        for (Movie movie : movies) {

            for (Actor actor : movie.getCast()) {

                if (actor.getFullName().equalsIgnoreCase(actorName.trim())) {

                    System.out.println("------------------------------------------");
                    System.out.println("Movie: " + movie.getName());
                    System.out.println("Year: " + movie.getYear());
                    System.out.println("Role: " + actor.getRole());
                }
            }
        }

        System.out.println("------------------------------------------");
    }

    public void printAllActors(Map<String, List<String>> actorsAndRoles) {

        if (actorsAndRoles == null || actorsAndRoles.isEmpty()) {
            System.out.println("No actors found.");
            return;
        }

        List<String> actorNames = new ArrayList<>(actorsAndRoles.keySet());

        for (int i = 0; i < actorNames.size() - 1; i++) {
            for (int j = 0; j < actorNames.size() - 1 - i; j++) {

                if (actorNames.get(j).compareToIgnoreCase(actorNames.get(j + 1)) > 0) {
                    String temp = actorNames.get(j);
                    actorNames.set(j, actorNames.get(j + 1));
                    actorNames.set(j + 1, temp);
                }
            }
        }

        System.out.println("\n========== ALL UNIQUE ACTORS ==========");

        for (String actorName : actorNames) {
            System.out.println("\n" + actorName);

            List<String> roles = actorsAndRoles.get(actorName);

            for (String role : roles) {
                System.out.println("  Role: " + role);
            }
        }

        System.out.println("=======================================");
    }
}
