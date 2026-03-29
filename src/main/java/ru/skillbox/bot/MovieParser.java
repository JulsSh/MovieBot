package ru.skillbox.bot;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import ru.skillbox.bot.game.Movie;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class MovieParser {
    private static final int MOVIE_TITLE_INDEX = 0;
    private static final int MOVIE_IMAGE_PATH_INDEX = 1;

    public List<Movie>  parseMovies(String csvFilePath){

        List<Movie> movies = new ArrayList<>();
        InputStream inputStream = getClass().getResourceAsStream(csvFilePath);
        if(inputStream== null){
            throw new RuntimeException("Couldnt read file %s.".formatted(csvFilePath));
        }
        try{
            CSVFormat csvFormat =  CSVFormat.Builder.create()
                    .setHeader()
                    .setSkipHeaderRecord(true)
                    .build();
            CSVParser csvparser = csvFormat.parse(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
            for(CSVRecord movieRecords : csvparser){
                String title = movieRecords.get(MOVIE_TITLE_INDEX);
                String imagePath = movieRecords.get(MOVIE_IMAGE_PATH_INDEX);

             Movie   movie=  new Movie(title,imagePath);
             movies.add(movie);
            }
        }catch(IOException e){
            e.printStackTrace();
        }
        return movies;
    }
}
