package com.example.mediaexplorer.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "favorites")
public class FavoriteMovie {

    @PrimaryKey
    public int id;

    public String title;
    public String overview;
    public int poster;
    public double rating;
    public String trailerUrl;
}
