package software.ulpgc.kata2.io;

import software.ulpgc.kata2.model.Movie;

import java.util.List;

public interface MovieReader {
    List<Movie> readAll();
}
