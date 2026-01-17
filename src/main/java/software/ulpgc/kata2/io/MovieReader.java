package software.ulpgc.kata2.io;

import software.ulpgc.kata2.model.Movie;

import java.util.stream.Stream;

public interface MovieReader {
    Stream<Movie> movies();
}
