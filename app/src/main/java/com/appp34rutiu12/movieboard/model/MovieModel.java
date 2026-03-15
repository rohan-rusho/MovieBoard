package com.appp34rutiu12.movieboard.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.io.Serializable;

@Entity(tableName = "movies")
public class MovieModel implements Serializable {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String title;
    private String genre;
    private float rating;
    private int releaseYear;
    private String posterUrl;
    private boolean isWatchlist;
    private boolean isTrending;
    private boolean isTopRated;
    private boolean isNewRelease;

    public MovieModel(String title, String genre, float rating, int releaseYear, String posterUrl, 
                      boolean isWatchlist, boolean isTrending, boolean isTopRated, boolean isNewRelease) {
        this.title = title;
        this.genre = genre;
        this.rating = rating;
        this.releaseYear = releaseYear;
        this.posterUrl = posterUrl;
        this.isWatchlist = isWatchlist;
        this.isTrending = isTrending;
        this.isTopRated = isTopRated;
        this.isNewRelease = isNewRelease;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }
    public int getReleaseYear() { return releaseYear; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }
    public String getPosterUrl() { return posterUrl; }
    public void setPosterUrl(String posterUrl) { this.posterUrl = posterUrl; }
    public boolean isWatchlist() { return isWatchlist; }
    public void setWatchlist(boolean watchlist) { isWatchlist = watchlist; }
    public boolean isTrending() { return isTrending; }
    public void setTrending(boolean trending) { isTrending = trending; }
    public boolean isTopRated() { return isTopRated; }
    public void setTopRated(boolean topRated) { isTopRated = topRated; }
    public boolean isNewRelease() { return isNewRelease; }
    public void setNewRelease(boolean newRelease) { isNewRelease = newRelease; }
}
