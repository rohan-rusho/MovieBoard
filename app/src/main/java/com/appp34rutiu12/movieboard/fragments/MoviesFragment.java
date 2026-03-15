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
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MoviesFragment extends Fragment implements MovieAdapter.OnMovieActionListener {

    private MovieViewModel viewModel;
    private MovieAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_movies, container, false);

        RecyclerView rvMovies = view.findViewById(R.id.rvMovies);
        FloatingActionButton fabAdd = view.findViewById(R.id.fabAddMovie);

        adapter = new MovieAdapter(false, true, this);
        rvMovies.setLayoutManager(new LinearLayoutManager(getContext()));
        rvMovies.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(MovieViewModel.class);
        viewModel.getAllMovies().observe(getViewLifecycleOwner(), movies -> adapter.setMovies(movies));

        fabAdd.setOnClickListener(v -> showAddEditDialog(null));

        return view;
    }

    private void showAddEditDialog(MovieModel movieToEdit) {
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

        if (movieToEdit != null) {
            tvTitle.setText("Edit Movie");
            etTitle.setText(movieToEdit.getTitle());
            etGenre.setText(movieToEdit.getGenre());
            etRating.setText(String.valueOf(movieToEdit.getRating()));
            etYear.setText(String.valueOf(movieToEdit.getReleaseYear()));
            etPoster.setText(movieToEdit.getPosterUrl());
            cbWatchlist.setChecked(movieToEdit.isWatchlist());
            btnSave.setText("Update Movie");
        }

        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String genre = etGenre.getText().toString().trim();
            String ratingStr = etRating.getText().toString().trim();
            String yearStr = etYear.getText().toString().trim();
            String poster = etPoster.getText().toString().trim();
            boolean inWatchlist = cbWatchlist.isChecked();

            if (title.isEmpty() || genre.isEmpty() || ratingStr.isEmpty() || yearStr.isEmpty()) {
                Toast.makeText(getContext(), "Please fill all required fields", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                float rating = Float.parseFloat(ratingStr);
                int year = Integer.parseInt(yearStr);

                if (movieToEdit == null) {
                    MovieModel newMovie = new MovieModel(title, genre, rating, year, poster, inWatchlist, false, false, true);
                    viewModel.insert(newMovie);
                    Toast.makeText(getContext(), "Movie added", Toast.LENGTH_SHORT).show();
                } else {
                    movieToEdit.setTitle(title);
                    movieToEdit.setGenre(genre);
                    movieToEdit.setRating(rating);
                    movieToEdit.setReleaseYear(year);
                    movieToEdit.setPosterUrl(poster);
                    movieToEdit.setWatchlist(inWatchlist);
                    viewModel.update(movieToEdit);
                    Toast.makeText(getContext(), "Movie updated", Toast.LENGTH_SHORT).show();
                }
                dialog.dismiss();
            } catch (NumberFormatException e) {
                Toast.makeText(getContext(), "Invalid number format", Toast.LENGTH_SHORT).show();
            }
        });

        dialog.show();
    }

    @Override
    public void onEdit(MovieModel movie) {
        showAddEditDialog(movie);
    }

    @Override
    public void onDelete(MovieModel movie) {
        new AlertDialog.Builder(getContext())
                .setTitle("Delete Movie")
                .setMessage("Are you sure you want to delete " + movie.getTitle() + "?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    viewModel.delete(movie);
                    Toast.makeText(getContext(), "Movie deleted", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public void onWatchlistToggle(MovieModel movie) {
        // Not used here
    }
}
