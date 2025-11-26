package org.example.Services;

import jakarta.transaction.Transactional;
import org.example.Entities.Genre;
import org.example.Entities.Movie;
import org.example.Entities.Series;
import org.example.Repositories.GenreRepository;
import org.example.Repositories.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class MovieService {
    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private GenreRepository genreRepository;

    @Transactional
    public List<Movie> getAllMovies(String title, String genreName) {
        if (genreName != null && !genreName.isEmpty()) {
            return movieRepository.findByTitleAndGenresNameOrderByTitleAsc(title, genreName);
        }
        if (title != null && !title.isEmpty()) {
            return movieRepository.findByTitleOrderByTitleAsc(title);
        }

        return movieRepository.findAll();
    }

    @Transactional
    public Optional<Movie> getMovieById(Long id) {
        return movieRepository.findById(id);
    }


    @Transactional
    public Movie createMovie(Movie movie) {
        return movieRepository.save(movie);
    }


    @Transactional
    public Movie updateMovie(Long id, Movie movieDetails) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));

        movie.setTitle(movieDetails.getTitle());
        movie.setSummary(movieDetails.getSummary());
        movie.setDuration(movieDetails.getDuration());
        movie.setImageUrl(movieDetails.getImageUrl());
        movie.setGenres(movieDetails.getGenres());

        Set<Genre> genresFromDb = new HashSet<>();

        for (Genre incompleteGenre : movieDetails.getGenres()) {
            Genre realGenre = genreRepository.findById(incompleteGenre.getId())
                    .orElseThrow(() -> new RuntimeException("Genre not found with id: " + incompleteGenre.getId()));
            genresFromDb.add(realGenre);
        }

        movie.setGenres(genresFromDb);

        if (movieDetails.getStatus() != null) {
            movie.setStatus(movieDetails.getStatus());
        }

        return movieRepository.save(movie);
    }

    @Transactional
    public void deleteMovie(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
        movieRepository.delete(movie);
    }


}
