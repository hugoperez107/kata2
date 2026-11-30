package software.ulpgc.kata2;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() throws IOException {

        String rawData = "Name\tYear\tDirector\tDuration\n" +
                "Spiderman\t2002\tRaimi\t121\n" +
                "Matrix\t1999\tWachowski\t136\n";

        try (InputStream is = new ByteArrayInputStream(rawData.getBytes())) {
            List<Movie> movies = toMovies(is);
            for (Movie movie : movies) {
                System.out.println(movie);
            }
        }
    }

    private static List<Movie> toMovies(InputStream is) throws IOException {

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
            List<String> strings = reader.readAllLines();
            List<Movie> result = new ArrayList<>();
            for (int i = 1; i < strings.size(); i++) {
                String line = strings.get(i).trim();
                if (line.isEmpty()) continue;
                result.add(toMovie(line));
            }
            return result;
        }
    }
    private static Movie toMovie(String string) {
        String[] fields = string.split("\t");
        return toMovie(fields);
    }

    private static Movie toMovie(String[] fields) {
        return new Movie(fields[0], toInt(fields[1]), fields[2], toInt(fields[3]));
    }

    private static int toInt(String field) {
        return Integer.parseInt(field.trim());
    }
}

