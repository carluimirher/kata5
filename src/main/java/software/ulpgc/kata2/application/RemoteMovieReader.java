package software.ulpgc.kata2.application;

import software.ulpgc.kata2.model.Movie;
import software.ulpgc.kata2.io.MovieReader;

import java.util.stream.Stream;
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
    public Stream<Movie> movies() {
        try {
            return loadFrom(new URL("https://datasets.imdbws.com/title.basics.tsv.gz"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private Stream<Movie> loadFrom(URL url) throws IOException {
        return loadFrom(url.openConnection());
    }

    private Stream<Movie> loadFrom(URLConnection connection) throws IOException {
        return loadFrom(unzip(connection.getInputStream()));
    }

    private Stream<Movie> loadFrom(InputStream inputStream) throws IOException {
        return loadFrom(toReader(inputStream)).onClose(()->close(inputStream));
    }

    private Stream<Movie> loadFrom(BufferedReader reader) {
        return reader.lines().skip(1).map(deserialize);
    }

    private void close(InputStream inputStream) {
        try {
            inputStream.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private BufferedReader toReader(InputStream inputStream) {
        return new BufferedReader(new InputStreamReader(inputStream));
    }

    private InputStream unzip(InputStream inputStream) throws IOException {
        return new GZIPInputStream(new BufferedInputStream(inputStream));
    }
}
