package software.ulpgc.kata2.application;

import software.ulpgc.kata2.model.Movie;
import software.ulpgc.kata2.io.MovieReader;

import java.util.ArrayList;
import java.util.List;
import java.io.*;
import java.net.URL;
import java.net.URLConnection;
import java.util.function.Function;
import java.util.zip.GZIPInputStream;

public class RemoteMovieReader implements MovieReader {
    private final Function<String, Movie> deserialize;

    public RemoteMovieReader(Function<String, Movie> deserialize) {
        this.deserialize = deserialize;
    }

    @Override
    public List<Movie> readAll() {
        try {
            return loadFrom(new URL("https://datasets.imdbws.com/title.basics.tsv.gz"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private List<Movie> loadFrom(URL url) throws IOException {
        return loadFrom(url.openConnection());
    }

    private List<Movie> loadFrom(URLConnection connection) throws IOException {
        InputStream inputStream = unzip(connection.getInputStream());
        return loadFrom(inputStream);
    }

    private InputStream unzip(InputStream inputStream) throws IOException {
        return new GZIPInputStream(new BufferedInputStream(inputStream));
    }

    private List<Movie> loadFrom(InputStream inputStream) throws IOException {
        return loadFrom(toReader(inputStream));
    }

    private BufferedReader toReader(InputStream inputStream) {
        return new BufferedReader(new InputStreamReader(inputStream));
    }

    private List<Movie> loadFrom(BufferedReader reader) throws IOException {
        List<Movie> list = new ArrayList<>();
        reader.readLine();
        while (true) {
            String line = reader.readLine();
            if (line == null) { break;}
            list.add(toMovie(line));
        }
        return list;
    }

    private Movie toMovie(String line) {
        return deserialize.apply(line);
    }
}
