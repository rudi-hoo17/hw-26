package util;

import com.fasterxml.jackson.databind.ObjectMapper;
import model.MoviesData;
import java.io.File;
import java.io.IOException;

public class JsonReader {
    public MoviesData readMovies(String filePath) {

        ObjectMapper mapper = new ObjectMapper();

        try {
            MoviesData moviesData = mapper.readValue(
                    new File(filePath),
                    MoviesData.class
            );

            return moviesData;

        } catch (IOException e) {
            System.out.println("Error reading JSON file: " + e.getMessage());
            return null;
        }
    }
}
