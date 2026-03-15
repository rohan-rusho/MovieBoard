package com.appp34rutiu12.movieboard.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.appp34rutiu12.movieboard.R;
import com.appp34rutiu12.movieboard.activities.MovieDetailsActivity;
import com.appp34rutiu12.movieboard.model.MovieModel;
import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    private List<MovieModel> movies = new ArrayList<>();
    private final boolean isHorizontal;
    private final boolean showActions;
    private OnMovieActionListener listener;

    public interface OnMovieActionListener {
        void onEdit(MovieModel movie);
        void onDelete(MovieModel movie);
        void onWatchlistToggle(MovieModel movie);
    }

    public MovieAdapter(boolean isHorizontal, boolean showActions, OnMovieActionListener listener) {
        this.isHorizontal = isHorizontal;
        this.showActions = showActions;
        this.listener = listener;
    }

    public void setMovies(List<MovieModel> movies) {
        this.movies = movies;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        int layoutId = isHorizontal ? R.layout.item_movie_horizontal : R.layout.item_movie_vertical;
        View view = LayoutInflater.from(parent.getContext()).inflate(layoutId, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        MovieModel movie = movies.get(position);
        holder.title.setText(movie.getTitle());
        holder.genre.setText(movie.getGenre());
        holder.rating.setText("⭐ " + movie.getRating());

        if (holder.year != null) {
            holder.year.setText(String.valueOf(movie.getReleaseYear()));
        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), MovieDetailsActivity.class);
            intent.putExtra("movie", movie);
            v.getContext().startActivity(intent);
        });

        if (holder.actionLayout != null) {
            holder.actionLayout.setVisibility(View.VISIBLE);
            if (showActions) {
                if (holder.editBtn != null) {
                    holder.editBtn.setVisibility(View.VISIBLE);
                    holder.editBtn.setOnClickListener(v -> {
                        if (listener != null) listener.onEdit(movie);
                    });
                }
                if (holder.deleteBtn != null) {
                    holder.deleteBtn.setVisibility(View.VISIBLE);
                    holder.deleteBtn.setOnClickListener(v -> {
                        if (listener != null) listener.onDelete(movie);
                    });
                }
                if (holder.watchlistBtn != null) holder.watchlistBtn.setVisibility(View.GONE);
            } else if (listener != null) {
                if (holder.editBtn != null) holder.editBtn.setVisibility(View.GONE);
                if (holder.deleteBtn != null) holder.deleteBtn.setVisibility(View.GONE);
                if (holder.watchlistBtn != null) {
                    holder.watchlistBtn.setVisibility(View.VISIBLE);
                    holder.watchlistBtn.setImageResource(android.R.drawable.btn_star_big_on);
                    holder.watchlistBtn.setOnClickListener(v -> listener.onWatchlistToggle(movie));
                }
            } else {
                holder.actionLayout.setVisibility(View.GONE);
            }
        }

        Glide.with(holder.itemView.getContext())
                .load(movie.getPosterUrl())
                .placeholder(R.drawable.ic_movie_clapper)
                .error(R.drawable.ic_movie_clapper)
                .into(holder.poster);
    }

    @Override
    public int getItemCount() {
        return movies.size();
    }

    static class MovieViewHolder extends RecyclerView.ViewHolder {
        ImageView poster;
        TextView title, genre, rating, year;
        ImageButton editBtn, deleteBtn, watchlistBtn;
        View actionLayout;

        public MovieViewHolder(@NonNull View itemView) {
            super(itemView);
            poster = itemView.findViewById(R.id.moviePoster);
            title = itemView.findViewById(R.id.movieTitle);
            genre = itemView.findViewById(R.id.movieGenre);
            rating = itemView.findViewById(R.id.movieRating);
            year = itemView.findViewById(R.id.movieYear);
            editBtn = itemView.findViewById(R.id.editButton);
            deleteBtn = itemView.findViewById(R.id.deleteButton);
            watchlistBtn = itemView.findViewById(R.id.watchlistButton);
            actionLayout = itemView.findViewById(R.id.actionLayout);
        }
    }
}
