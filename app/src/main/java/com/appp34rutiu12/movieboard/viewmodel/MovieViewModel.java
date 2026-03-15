package com.appp34rutiu12.movieboard.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.appp34rutiu12.movieboard.model.MovieModel;
import com.appp34rutiu12.movieboard.repository.MovieRepository;

import java.util.List;

public class MovieViewModel extends AndroidViewModel {
    private final MovieRepository repository;
    private final LiveData<List<MovieModel>> allMovies;
    private final LiveData<List<MovieModel>> watchlistMovies;
    private final LiveData<List<MovieModel>> trendingMovies;
    private final LiveData<List<MovieModel>> topRatedMovies;
    private final LiveData<List<MovieModel>> newReleases;

    public MovieViewModel(@NonNull Application application) {
        super(application);
        repository = new MovieRepository(application);
        allMovies = repository.getAllMovies();
        watchlistMovies = repository.getWatchlistMovies();
        trendingMovies = repository.getTrendingMovies();
        topRatedMovies = repository.getTopRatedMovies();
        newReleases = repository.getNewReleases();
    }

    public LiveData<List<MovieModel>> getAllMovies() { return allMovies; }
    public LiveData<List<MovieModel>> getWatchlistMovies() { return watchlistMovies; }
    public LiveData<List<MovieModel>> getTrendingMovies() { return trendingMovies; }
    public LiveData<List<MovieModel>> getTopRatedMovies() { return topRatedMovies; }
    public LiveData<List<MovieModel>> getNewReleases() { return newReleases; }

    public void insert(MovieModel movie) { repository.insert(movie); }
    public void update(MovieModel movie) { repository.update(movie); }
    public void delete(MovieModel movie) { repository.delete(movie); }
    public void deleteAll() { repository.deleteAll(); }
}
