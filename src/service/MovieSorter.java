package service;

import model.Movie;

import java.util.ArrayList;
import java.util.List;

public class MovieSorter {

    public List<Movie> sortByYear(List<Movie> movies, boolean ascending) {

        List<Movie> result = new ArrayList<>(movies);

        for (int i = 0; i < result.size() - 1; i++) {

            for (int j = 0; j < result.size() - 1 - i; j++) {

                boolean needSwap;

                if (ascending) {
                    needSwap = result.get(j).getYear()
                            > result.get(j + 1).getYear();
                } else {
                    needSwap = result.get(j).getYear()
                            < result.get(j + 1).getYear();
                }

                if (needSwap) {
                    Movie temp = result.get(j);
                    result.set(j, result.get(j + 1));
                    result.set(j + 1, temp);
                }
            }
        }

        return result;
    }

    public List<Movie> sortByName(List<Movie> movies, boolean ascending) {

        List<Movie> result = new ArrayList<>(movies);

        for (int i = 0; i < result.size() - 1; i++) {

            for (int j = 0; j < result.size() - 1 - i; j++) {

                int comparison = result.get(j).getName()
                        .compareToIgnoreCase(result.get(j + 1).getName());

                boolean needSwap;

                if (ascending) {
                    needSwap = comparison > 0;
                } else {
                    needSwap = comparison < 0;
                }

                if (needSwap) {
                    Movie temp = result.get(j);
                    result.set(j, result.get(j + 1));
                    result.set(j + 1, temp);
                }
            }
        }

        return result;
    }

    public List<Movie> sortByDirector(List<Movie> movies, boolean ascending) {

        List<Movie> result = new ArrayList<>(movies);

        for (int i = 0; i < result.size() - 1; i++) {

            for (int j = 0; j < result.size() - 1 - i; j++) {

                int comparison = result.get(j).getDirector().getFullName()
                        .compareToIgnoreCase(
                                result.get(j + 1).getDirector().getFullName()
                        );

                boolean needSwap;

                if (ascending) {
                    needSwap = comparison > 0;
                } else {
                    needSwap = comparison < 0;
                }

                if (needSwap) {
                    Movie temp = result.get(j);
                    result.set(j, result.get(j + 1));
                    result.set(j + 1, temp);
                }
            }
        }

        return result;
    }
}
