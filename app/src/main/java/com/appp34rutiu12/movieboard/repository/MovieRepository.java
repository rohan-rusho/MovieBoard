package com.appp34rutiu12.movieboard.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.appp34rutiu12.movieboard.database.MovieDao;
import com.appp34rutiu12.movieboard.database.MovieDatabase;
import com.appp34rutiu12.movieboard.model.MovieModel;

import java.util.List;

public class MovieRepository {
    private final MovieDao movieDao;
    private final LiveData<List<MovieModel>> allMovies;
    private final LiveData<List<MovieModel>> watchlistMovies;
    private final LiveData<List<MovieModel>> trendingMovies;
    private final LiveData<List<MovieModel>> topRatedMovies;
    private final LiveData<List<MovieModel>> newReleases;

    public MovieRepository(Application application) {
        MovieDatabase db = MovieDatabase.getDatabase(application);
        movieDao = db.movieDao();
        allMovies = movieDao.getAllMovies();
        watchlistMovies = movieDao.getWatchlistMovies();
        trendingMovies = movieDao.getTrendingMovies();
        topRatedMovies = movieDao.getTopRatedMovies();
        newReleases = movieDao.getNewReleases();
    }

    public LiveData<List<MovieModel>> getAllMovies() { return allMovies; }
    public LiveData<List<MovieModel>> getWatchlistMovies() { return watchlistMovies; }
    public LiveData<List<MovieModel>> getTrendingMovies() { return trendingMovies; }
    public LiveData<List<MovieModel>> getTopRatedMovies() { return topRatedMovies; }
    public LiveData<List<MovieModel>> getNewReleases() { return newReleases; }

    public void insert(MovieModel movie) {
        MovieDatabase.databaseWriteExecutor.execute(() -> movieDao.insert(movie));
    }

    public void update(MovieModel movie) {
        MovieDatabase.databaseWriteExecutor.execute(() -> movieDao.update(movie));
    }

    public void delete(MovieModel movie) {
        MovieDatabase.databaseWriteExecutor.execute(() -> movieDao.delete(movie));
    }

    public void deleteAll() {
        MovieDatabase.databaseWriteExecutor.execute(movieDao::deleteAll);
    }
}
