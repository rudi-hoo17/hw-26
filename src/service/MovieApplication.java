package service;

import model.Movie;
import model.MoviesData;
import util.JsonReader;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class MovieApplication {
    public void start() {

        JsonReader jsonReader = new JsonReader();
        MoviesData moviesData = jsonReader.readMovies("data/movies.json");

        if (moviesData == null) {
            return;
        }

        System.out.println("JSON file loaded successfully!");

        List<Movie> movies = moviesData.getMovies();

        MovieService movieService = new MovieService();
        MovieSearchService searchService = new MovieSearchService();
        MovieSorter movieSorter = new MovieSorter();
        MovieMapService movieMapService = new MovieMapService();

        Map<String, List<Movie>> moviesByActor =
                movieMapService.createMoviesByActor(movies);

        Map<String, List<Movie>> moviesByDirector =
                movieMapService.createMoviesByDirector(movies);

        Map<Integer, List<Movie>> moviesByYear =
                movieMapService.createMoviesByYear(movies);

        Map<String, List<String>> actorsAndRoles =
                movieMapService.createActorsAndRoles(movies);

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n========== MOVIES MENU ==========");
            System.out.println("1. Show all movies");
            System.out.println("2. Search movie by full name");
            System.out.println("3. Search movie by part of name");
            System.out.println("4. Sort movies by year");
            System.out.println("5. Sort movies by name");
            System.out.println("6. Sort movies by director");
            System.out.println("7. Search movies by actor");
            System.out.println("8. Search movies by director");
            System.out.println("9. Search movies by year");
            System.out.println("10. Show all unique actors and their roles");
            System.out.println("0. Exit");
            System.out.println("=================================");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    movieService.printMovies(movies);
                    break;

                case 2:
                    System.out.print("Enter movie name: ");
                    String fullName = scanner.nextLine();

                    List<Movie> fullNameResult =
                            searchService.searchByFullName(movies, fullName);

                    movieService.printMovies(fullNameResult);
                    break;

                case 3:
                    System.out.print("Enter part of movie name: ");
                    String partName = scanner.nextLine();

                    List<Movie> partNameResult =
                            searchService.searchByPartName(movies, partName);

                    movieService.printMovies(partNameResult);
                    break;

                case 4:
                    System.out.println("1. Ascending");
                    System.out.println("2. Descending");
                    System.out.print("Choose sorting direction: ");

                    int yearDirection = scanner.nextInt();
                    scanner.nextLine();

                    if (yearDirection == 1) {
                        movieService.printMovies(movieSorter.sortByYear(movies, true));
                    } else if (yearDirection == 2) {
                        movieService.printMovies(movieSorter.sortByYear(movies, false));
                    } else {
                        System.out.println("Invalid direction!");
                    }
                    break;

                case 5:
                    System.out.println("1. Ascending");
                    System.out.println("2. Descending");
                    System.out.print("Choose sorting direction: ");

                    int nameDirection = scanner.nextInt();
                    scanner.nextLine();

                    if (nameDirection == 1) {
                        movieService.printMovies(movieSorter.sortByName(movies, true));
                    } else if (nameDirection == 2) {
                        movieService.printMovies(movieSorter.sortByName(movies, false));
                    } else {
                        System.out.println("Invalid direction!");
                    }
                    break;

                case 6:
                    System.out.println("1. Ascending");
                    System.out.println("2. Descending");
                    System.out.print("Choose sorting direction: ");

                    int directorDirection = scanner.nextInt();
                    scanner.nextLine();

                    if (directorDirection == 1) {
                        movieService.printMovies(movieSorter.sortByDirector(movies, true));
                    } else if (directorDirection == 2) {
                        movieService.printMovies(movieSorter.sortByDirector(movies, false));
                    } else {
                        System.out.println("Invalid direction!");
                    }
                    break;

                case 7:
                    System.out.print("Enter actor name: ");
                    String actorName = scanner.nextLine();

                    List<Movie> actorMovies =
                            movieMapService.searchByActor(moviesByActor, actorName);

                    movieService.printActorMovies(actorMovies, actorName);
                    break;

                case 8:
                    System.out.print("Enter director name: ");
                    String directorName = scanner.nextLine();

                    List<Movie> directorMovies =
                            movieMapService.searchByDirector(moviesByDirector, directorName);

                    movieService.printMovies(directorMovies);
                    break;

                case 9:
                    System.out.print("Enter release year: ");
                    int year = scanner.nextInt();
                    scanner.nextLine();

                    List<Movie> yearMovies =
                            movieMapService.searchByYear(moviesByYear, year);

                    movieService.printMovies(yearMovies);
                    break;

                case 10:
                    movieService.printAllActors(actorsAndRoles);
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid option! Try again.");
            }
        }
    }
}
