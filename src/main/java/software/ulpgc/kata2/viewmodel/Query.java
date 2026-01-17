package software.ulpgc.kata2.viewmodel;

import software.ulpgc.kata2.io.MovieReader;
import software.ulpgc.kata2.model.Movie;

import java.util.Map;

import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

public class Query {
    private final MovieReader store;

    public Query(MovieReader store) {
        this.store = store;
    }

    public Map<Integer, Long> movieCountPerYear() {
        return store.movies().collect(groupingBy(Movie::year, counting()));
    }
}
