package com.example.mediaexplorer;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mediaexplorer.database.AppDatabase;
import com.example.mediaexplorer.database.FavoriteMovie;
import com.example.mediaexplorer.model.Movie;
import com.google.gson.Gson;

public class MovieDetailActivity extends AppCompatActivity {

    ImageView imgPoster;
    TextView tvTitle, tvGenre, tvYear, tvDirector, tvRating, tvDescription;
    Button btnTrailer, btnFavorite;
    Movie movie;
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_movie_detail);

        imgPoster = findViewById(R.id.imgPoster);
        tvTitle = findViewById(R.id.tvTitle);
        tvGenre = findViewById(R.id.tvGenre);
        tvYear = findViewById(R.id.tvYear);
        tvDirector = findViewById(R.id.tvDirector);
        tvRating = findViewById(R.id.tvRating);
        tvDescription = findViewById(R.id.tvDescription);
        btnTrailer = findViewById(R.id.btnTrailer);
        btnFavorite = findViewById(R.id.btnFavorite);

        db = AppDatabase.getInstance(this);

        movie = (Movie) getIntent().getSerializableExtra("MOVIE");

        imgPoster.setImageResource(movie.getPoster());
        tvTitle.setText(movie.getTitle());
        tvGenre.setText(movie.getGenre());
        tvYear.setText(movie.getYear());
        tvDirector.setText(movie.getDirector());
        tvRating.setText(String.valueOf(movie.getRating()));
        tvDescription.setText(movie.getDescription());

        btnTrailer.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(movie.getTrailerUrl()));
            startActivity(intent);
        });

        btnFavorite.setText(movie.isFavorite() ? "Убрать из избранного" : "В избранное");

        btnFavorite.setOnClickListener(v -> {
            movie.setFavorite(!movie.isFavorite());
            db.movieDao().update(movie);
            btnFavorite.setText(movie.isFavorite() ? "Убрать из избранного" : "В избранное");
        });
    }
}