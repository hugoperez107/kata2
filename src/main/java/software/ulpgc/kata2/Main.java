package software.ulpgc.kata2;

import java.io.*;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws IOException {
        try (InputStream is = Main.class.getResourceAsStream("/movies.tsv")) {
            if (is == null) throw new FileNotFoundException("No se encontró /movies.tsv en resources");
            List<Movie> movies = toMovies(is);
            Map<String, Long> summary = movies.stream()
                    .collect(Collectors.groupingBy(Movie::director, Collectors.counting()));
            writeSummary(summary, System.out);
        }
    }

    private static void writeSummary(Map<String, Long> summary, OutputStream os) throws IOException {

        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os))) {
            writer.write("SUMMARY - MOVIES PER DIRECTOR\n");
            for (Map.Entry<String, Long> entry : summary.entrySet()) {
                writer.write(entry.getKey() + ": " + entry.getValue() + " movie(s)\n");
            }
            writer.flush();
        }
    }

    private static List<Movie> toMovies(InputStream is) throws IOException {

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
            List<String> strings = reader.readAllLines();
            List<Movie> result = new ArrayList<>();
            for (int i=1; i<strings.size(); i++){
                String line = strings.get(i);
                if (line.isEmpty()) continue;
                result.add(toMovie(line));
            }
            return result;
        }
    }

    private static Movie toMovie(String line) {
        return toMovie(line.split("\t"));
    }

    private static Movie toMovie(String[] fields) {
        return new Movie(fields[0], toInt(fields[1]), fields[2], toInt(fields[3]));
    }

    private static int toInt(String field) {
        return Integer.parseInt(field.trim());
    }
}

