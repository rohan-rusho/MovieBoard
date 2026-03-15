package com.appp34rutiu12.movieboard.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.appp34rutiu12.movieboard.R;
import com.appp34rutiu12.movieboard.viewmodel.MovieViewModel;
import com.google.android.material.card.MaterialCardView;

public class SettingsFragment extends Fragment {

    private MovieViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        viewModel = new ViewModelProvider(this).get(MovieViewModel.class);

        MaterialCardView cardClearAll = view.findViewById(R.id.cardClearAll);
        cardClearAll.setOnClickListener(v -> showClearAllConfirmation());

        return view;
    }

    private void showClearAllConfirmation() {
        new AlertDialog.Builder(getContext())
                .setTitle("Clear All Data")
                .setMessage("Are you sure you want to delete all movies and reset your collection? This action cannot be undone.")
                .setPositiveButton("Clear All", (dialog, which) -> {
                    viewModel.deleteAll();
                    Toast.makeText(getContext(), "All data cleared", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
