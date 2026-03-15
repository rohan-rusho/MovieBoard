package com.appp34rutiu12.movieboard.fragments;

import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.appp34rutiu12.movieboard.R;
import com.appp34rutiu12.movieboard.adapter.MovieAdapter;
import com.appp34rutiu12.movieboard.adapter.SliderAdapter;
import com.appp34rutiu12.movieboard.model.MovieModel;
import com.appp34rutiu12.movieboard.viewmodel.MovieViewModel;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DashboardFragment extends Fragment {

    private MovieViewModel viewModel;
    private MovieAdapter trendingAdapter, topRatedAdapter, searchAdapter;
    private SliderAdapter sliderAdapter;
    private ViewPager2 vpFeatured;
    private final Handler sliderHandler = new Handler();
    
    private EditText etSearch;
    private LinearLayout llSearchResults, llDefaultSections;
    private List<MovieModel> allMoviesList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);

        vpFeatured = view.findViewById(R.id.vpFeatured);
        RecyclerView rvTrending = view.findViewById(R.id.rvTrending);
        RecyclerView rvTopRated = view.findViewById(R.id.rvTopRated);
        RecyclerView rvSearch = view.findViewById(R.id.rvSearch);
        
        etSearch = view.findViewById(R.id.etSearch);
        llSearchResults = view.findViewById(R.id.llSearchResults);
        llDefaultSections = view.findViewById(R.id.llDefaultSections);

        sliderAdapter = new SliderAdapter();
        vpFeatured.setAdapter(sliderAdapter);
        vpFeatured.setOffscreenPageLimit(3);

        setupRecyclerView(rvTrending, trendingAdapter = new MovieAdapter(true, false, null));
        setupRecyclerView(rvTopRated, topRatedAdapter = new MovieAdapter(true, false, null));
        setupRecyclerView(rvSearch, searchAdapter = new MovieAdapter(true, false, null));

        viewModel = new ViewModelProvider(this).get(MovieViewModel.class);

        // Fetch all movies to local list for searching
        viewModel.getAllMovies().observe(getViewLifecycleOwner(), movies -> {
            allMoviesList = movies;
        });

        viewModel.getTrendingMovies().observe(getViewLifecycleOwner(), movies -> {
            trendingAdapter.setMovies(movies);
            sliderAdapter.setMovies(movies);
        });
        
        viewModel.getTopRatedMovies().observe(getViewLifecycleOwner(), movies -> topRatedAdapter.setMovies(movies));

        setupSearch();
        startAutoSlider();

        return view;
    }

    private void setupSearch() {
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString().toLowerCase().trim();
                if (query.isEmpty()) {
                    llSearchResults.setVisibility(View.GONE);
                    llDefaultSections.setVisibility(View.VISIBLE);
                } else {
                    llSearchResults.setVisibility(View.VISIBLE);
                    llDefaultSections.setVisibility(View.GONE);
                    filterMovies(query);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void filterMovies(String query) {
        List<MovieModel> filteredList = allMoviesList.stream()
                .filter(movie -> movie.getTitle().toLowerCase().contains(query) || 
                                movie.getGenre().toLowerCase().contains(query))
                .collect(Collectors.toList());
        searchAdapter.setMovies(filteredList);
    }

    private void setupRecyclerView(RecyclerView rv, MovieAdapter adapter) {
        rv.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        rv.setAdapter(adapter);
    }

    private final Runnable sliderRunnable = new Runnable() {
        @Override
        public void run() {
            int currentItem = vpFeatured.getCurrentItem();
            int totalItems = sliderAdapter.getItemCount();
            if (totalItems > 0) {
                vpFeatured.setCurrentItem((currentItem + 1) % totalItems);
                sliderHandler.postDelayed(this, 3000);
            }
        }
    };

    private void startAutoSlider() {
        sliderHandler.postDelayed(sliderRunnable, 3000);
    }

    @Override
    public void onPause() {
        super.onPause();
        sliderHandler.removeCallbacks(sliderRunnable);
    }

    @Override
    public void onResume() {
        super.onResume();
        sliderHandler.postDelayed(sliderRunnable, 3000);
    }
}
