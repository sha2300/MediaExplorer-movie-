package com.example.mediaexplorer.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.io.Serializable;

@Entity(tableName = "movies")
public class Movie implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String title;
    private String description;
    private int poster; // drawable
    private double rating;
    private String year;
    private String genre;
    private String director;
    private String trailerUrl;
    private boolean isFavorite;

    public Movie(String title, String description, int poster, double rating,
                 String year, String genre, String director, String trailerUrl, boolean isFavorite) {
        this.title = title;
        this.description = description;
        this.poster = poster;
        this.rating = rating;
        this.year = year;
        this.genre = genre;
        this.director = director;
        this.trailerUrl = trailerUrl;
        this.isFavorite = isFavorite;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public int getPoster() { return poster; }
    public double getRating() { return rating; }
    public String getYear() { return year; }
    public String getGenre() { return genre; }
    public String getDirector() { return director; }
    public String getTrailerUrl() { return trailerUrl; }
    public boolean isFavorite() { return isFavorite; }
    public void setFavorite(boolean favorite) { isFavorite = favorite; }
}
