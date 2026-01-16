package software.ulpgc.kata2;

import java.io.*;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.GZIPInputStream;

public class RemoteMovieReader implements MovieReader {


    public RemoteMovieReader() {

    }

    @Override
    public List<Movie> readAll() {
        List<Movie> movies = new ArrayList<>();
        while (true) {
            Movie movie = readMovie();
            if (movie == null) {break;}
            movies.add(movie);
        }
        return movies;
    }
}
