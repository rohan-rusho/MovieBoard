package com.appp34rutiu12.movieboard.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.appp34rutiu12.movieboard.model.MovieModel;

import java.util.List;

@Dao
public interface MovieDao {
    @Insert
    void insert(MovieModel movie);

    @Update
    void update(MovieModel movie);

    @Delete
    void delete(MovieModel movie);

    @Query("DELETE FROM movies")
    void deleteAll();

    @Query("SELECT * FROM movies ORDER BY id DESC")
    LiveData<List<MovieModel>> getAllMovies();

    @Query("SELECT * FROM movies WHERE isWatchlist = 1 ORDER BY id DESC")
    LiveData<List<MovieModel>> getWatchlistMovies();

    @Query("SELECT * FROM movies WHERE isTrending = 1")
    LiveData<List<MovieModel>> getTrendingMovies();

    @Query("SELECT * FROM movies WHERE isTopRated = 1")
    LiveData<List<MovieModel>> getTopRatedMovies();

    @Query("SELECT * FROM movies WHERE isNewRelease = 1")
    LiveData<List<MovieModel>> getNewReleases();
}
