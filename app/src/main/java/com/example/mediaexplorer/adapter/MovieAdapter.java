package com.example.mediaexplorer.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mediaexplorer.MainActivity;
import com.example.mediaexplorer.MovieDetailActivity;
import com.example.mediaexplorer.R;
import com.example.mediaexplorer.model.Movie;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    private Context context;
    private List<Movie> movies;
    private List<Movie> allMovies;

    public MovieAdapter(Context context, List<Movie> movies) {
        this.context = context;
        this.movies = movies;
        this.allMovies = new ArrayList<>(movies);
    }

    public MovieAdapter(MainActivity context, List<android.graphics.Movie> movieList) {
    }

    @Override
    public MovieViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_movie, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(MovieViewHolder holder, int position) {
        Movie movie = movies.get(position);
        holder.tvTitle.setText(movie.getTitle());
        holder.tvGenre.setText(movie.getGenre());
        holder.imgPoster.setImageResource(movie.getPoster());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, MovieDetailActivity.class);
            intent.putExtra("MOVIE", movie);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return movies.size();
    }

    // фильтр поиска
    public void filter(String text) {
        movies.clear();
        if (text.isEmpty()) {
            movies.addAll(allMovies);
        } else {
            text = text.toLowerCase();
            for (Movie movie : allMovies) {
                if (movie.getTitle().toLowerCase().contains(text)) {
                    movies.add(movie);
                }
            }
        }
        notifyDataSetChanged();
    }

    public void updateList(List<Movie> newList) {
        movies.clear();
        movies.addAll(newList);
        notifyDataSetChanged();
    }

    public static class MovieViewHolder extends RecyclerView.ViewHolder {
        ImageView imgPoster;
        TextView tvTitle, tvGenre;

        public MovieViewHolder(View itemView) {
            super(itemView);
            imgPoster = itemView.findViewById(R.id.imgPoster);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvGenre = itemView.findViewById(R.id.tvGenre);
        }
    }
}