package services;

import models.Movie;
import java.util.LinkedHashMap;

public class MovieService {
    private LinkedHashMap<Integer, Movie> movies = new LinkedHashMap<>();

    public void addMovie(Movie movie) {
        movies.put(movie.getId(), movie);
    }

    public void displayAllMovies() {
        System.out.println("Available Movies:");
        for (Movie movie : movies.values()) {
            System.out.println(movie);
        }
    }

    public Movie getMovieById(int id) {
        return movies.get(id);
    }
}