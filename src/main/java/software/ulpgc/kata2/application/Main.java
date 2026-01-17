package software.ulpgc.kata2.application;

import software.ulpgc.kata2.model.Movie;
import software.ulpgc.kata2.viewmodel.Histogram;
import software.ulpgc.kata2.tasks.HistogramBuilder;

import java.util.stream.Stream;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Stream<Movie> movies = new RemoteMovieReader(Main::fromTsv).movies()
                .filter(m->m.year() > 1900)
                .filter(m->m.year() < 2025)
                .limit(10_000);
        Histogram histogram = HistogramBuilder.with(movies)
                .title("Movies per year")
                .x("Year")
                .y("Frequency")
                .legend("Movies")
                .build(Movie::year);
        MainFrame.create()
                .display(histogram)
                .setVisible(true);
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
