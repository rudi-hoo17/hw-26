package service;

import model.Actor;
import model.Movie;

import java.util.List;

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
}
