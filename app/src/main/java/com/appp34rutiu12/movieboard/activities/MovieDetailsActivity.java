package com.appp34rutiu12.movieboard.activities;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;

import com.appp34rutiu12.movieboard.R;
import com.appp34rutiu12.movieboard.model.MovieModel;
import com.appp34rutiu12.movieboard.viewmodel.MovieViewModel;
import com.bumptech.glide.Glide;
import com.google.android.material.button.MaterialButton;

public class MovieDetailsActivity extends AppCompatActivity {

    private MovieModel movie;
    private MovieViewModel viewModel;
    
    private ImageView ivPoster;
    private TextView tvTitle, tvRating, tvGenre, tvYear;
    private MaterialButton btnEdit, btnDelete;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_movie_details);

        movie = (MovieModel) getIntent().getSerializableExtra("movie");
        if (movie == null) {
            finish();
            return;
        }

        viewModel = new ViewModelProvider(this).get(MovieViewModel.class);

        initViews();
        setupToolbar();
        displayMovieDetails();

        btnEdit.setOnClickListener(v -> showEditDialog());
        btnDelete.setOnClickListener(v -> showDeleteConfirmation());
    }

    private void initViews() {
        ivPoster = findViewById(R.id.ivDetailPoster);
        tvTitle = findViewById(R.id.tvDetailTitle);
        tvRating = findViewById(R.id.tvDetailRating);
        tvGenre = findViewById(R.id.tvDetailGenre);
        tvYear = findViewById(R.id.tvDetailYear);
        btnEdit = findViewById(R.id.btnDetailEdit);
        btnDelete = findViewById(R.id.btnDetailDelete);
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("");
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());
    }

    private void displayMovieDetails() {
        tvTitle.setText(movie.getTitle());
        tvRating.setText("⭐ " + movie.getRating());
        tvGenre.setText(movie.getGenre());
        tvYear.setText(String.valueOf(movie.getReleaseYear()));

        Glide.with(this)
                .load(movie.getPosterUrl())
                .placeholder(R.drawable.ic_movie_clapper)
                .into(ivPoster);
    }

    private void showEditDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.Theme_MovieBoard);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_movie, null);
        builder.setView(dialogView);

        TextView diagTitle = dialogView.findViewById(R.id.dialogTitle);
        EditText etTitle = dialogView.findViewById(R.id.etTitle);
        EditText etGenre = dialogView.findViewById(R.id.etGenre);
        EditText etRating = dialogView.findViewById(R.id.etRating);
        EditText etYear = dialogView.findViewById(R.id.etYear);
        EditText etPoster = dialogView.findViewById(R.id.etPosterUrl);
        CheckBox cbWatchlist = dialogView.findViewById(R.id.cbWatchlist);
        MaterialButton btnSave = dialogView.findViewById(R.id.btnSave);

        diagTitle.setText("Edit Movie");
        etTitle.setText(movie.getTitle());
        etGenre.setText(movie.getGenre());
        etRating.setText(String.valueOf(movie.getRating()));
        etYear.setText(String.valueOf(movie.getReleaseYear()));
        etPoster.setText(movie.getPosterUrl());
        cbWatchlist.setChecked(movie.isWatchlist());
        btnSave.setText("Update Changes");

        AlertDialog dialog = builder.create();

        btnSave.setOnClickListener(v -> {
            movie.setTitle(etTitle.getText().toString());
            movie.setGenre(etGenre.getText().toString());
            movie.setRating(Float.parseFloat(etRating.getText().toString()));
            movie.setReleaseYear(Integer.parseInt(etYear.getText().toString()));
            movie.setPosterUrl(etPoster.getText().toString());
            movie.setWatchlist(cbWatchlist.isChecked());

            viewModel.update(movie);
            displayMovieDetails();
            Toast.makeText(this, "Updated successfully", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        });

        dialog.show();
    }

    private void showDeleteConfirmation() {
        new AlertDialog.Builder(this)
                .setTitle("Delete Movie")
                .setMessage("Are you sure you want to permanently delete " + movie.getTitle() + "?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    viewModel.delete(movie);
                    Toast.makeText(this, "Movie deleted", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
