package com.example.mediaexplorer.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.mediaexplorer.model.Movie;

import java.util.List;

@Dao
public interface MovieDao {

    @Insert
    void insert(Movie movie);

    @Update
    void update(Movie movie);

    @Query("SELECT * FROM movies")
    List<Movie> getAllMovies();

    @Query("SELECT * FROM movies WHERE isFavorite = 1")
    List<Movie> getFavoriteMovies();

    @Query("SELECT * FROM movies WHERE title LIKE '%' || :search || '%'")
    List<Movie> searchMovies(String search);
}
