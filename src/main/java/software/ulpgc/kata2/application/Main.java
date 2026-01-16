package software.ulpgc.kata2.application;

import software.ulpgc.kata2.model.Movie;
import software.ulpgc.kata2.viewmodel.Histogram;
import software.ulpgc.kata2.tasks.HistogramBuilder;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Movie> movies = new RemoteMovieReader(Main::fromTsv).readAll();
        Histogram histogram = new HistogramBuilder(movies).build(Movie::year);
        for (int bin : histogram) {
            System.out.println(bin + ": " + histogram.count(bin));
        }
    }

    private static Movie fromTsv(String line) {
        return fromTsv(line.split("\t"));
    }

    private static Movie fromTsv(String[] split) {
        return new Movie(
                split[2],
                toInt(split[5]),
                toInt(split[7])
        );
    }

    private static int toInt(String s) {
        if (s.equals("\\N")) {
            return -1;
        }
        return Integer.parseInt(s);
    }
}
