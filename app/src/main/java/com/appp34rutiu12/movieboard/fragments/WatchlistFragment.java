package com.appp34rutiu12.movieboard.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.appp34rutiu12.movieboard.R;
import com.appp34rutiu12.movieboard.adapter.MovieAdapter;
import com.appp34rutiu12.movieboard.model.MovieModel;
import com.appp34rutiu12.movieboard.viewmodel.MovieViewModel;
import com.google.android.material.button.MaterialButton;

public class WatchlistFragment extends Fragment implements MovieAdapter.OnMovieActionListener {

    private MovieViewModel viewModel;
    private MovieAdapter adapter;
    private TextView tvEmpty;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_watchlist, container, false);

        RecyclerView rvWatchlist = view.findViewById(R.id.rvWatchlist);
        tvEmpty = view.findViewById(R.id.tvEmpty);

        // Setting showActions to true to enable edit/delete in watchlist
        adapter = new MovieAdapter(false, true, this);
        rvWatchlist.setLayoutManager(new LinearLayoutManager(getContext()));
        rvWatchlist.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(MovieViewModel.class);
        viewModel.getWatchlistMovies().observe(getViewLifecycleOwner(), movies -> {
            adapter.setMovies(movies);
            tvEmpty.setVisibility(movies.isEmpty() ? View.VISIBLE : View.GONE);
        });

        return view;
    }

    private void showEditDialog(MovieModel movie) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext(), R.style.Theme_MovieBoard);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_movie, null);
        builder.setView(dialogView);

        TextView tvTitle = dialogView.findViewById(R.id.dialogTitle);
        EditText etTitle = dialogView.findViewById(R.id.etTitle);
        EditText etGenre = dialogView.findViewById(R.id.etGenre);
        EditText etRating = dialogView.findViewById(R.id.etRating);
        EditText etYear = dialogView.findViewById(R.id.etYear);
        EditText etPoster = dialogView.findViewById(R.id.etPosterUrl);
        CheckBox cbWatchlist = dialogView.findViewById(R.id.cbWatchlist);
        MaterialButton btnSave = dialogView.findViewById(R.id.btnSave);

        AlertDialog dialog = builder.create();

        tvTitle.setText("Edit Watchlist Movie");
        etTitle.setText(movie.getTitle());
        etGenre.setText(movie.getGenre());
        etRating.setText(String.valueOf(movie.getRating()));
        etYear.setText(String.valueOf(movie.getReleaseYear()));
        etPoster.setText(movie.getPosterUrl());
        cbWatchlist.setChecked(movie.isWatchlist());
        btnSave.setText("Update Movie");

        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String genre = etGenre.getText().toString().trim();
            String ratingStr = etRating.getText().toString().trim();
            String yearStr = etYear.getText().toString().trim();
            String poster = etPoster.getText().toString().trim();
            boolean inWatchlist = cbWatchlist.isChecked();

            if (title.isEmpty() || genre.isEmpty() || ratingStr.isEmpty() || yearStr.isEmpty()) {
                Toast.makeText(getContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                movie.setTitle(title);
                movie.setGenre(genre);
                movie.setRating(Float.parseFloat(ratingStr));
                movie.setReleaseYear(Integer.parseInt(yearStr));
                movie.setPosterUrl(poster);
                movie.setWatchlist(inWatchlist);
                
                viewModel.update(movie);
                Toast.makeText(getContext(), "Updated", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            } catch (Exception e) {
                Toast.makeText(getContext(), "Invalid input", Toast.LENGTH_SHORT).show();
            }
        });

        dialog.show();
    }

    @Override
    public void onEdit(MovieModel movie) {
        showEditDialog(movie);
    }

    @Override
    public void onDelete(MovieModel movie) {
        new AlertDialog.Builder(getContext())
                .setTitle("Delete Movie")
                .setMessage("Delete " + movie.getTitle() + " permanently?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    viewModel.delete(movie);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public void onWatchlistToggle(MovieModel movie) {
        // This button is not visible in the current vertical layout configuration
    }
}
