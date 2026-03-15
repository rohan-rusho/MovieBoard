package com.appp34rutiu12.movieboard.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.appp34rutiu12.movieboard.fragments.DashboardFragment;
import com.appp34rutiu12.movieboard.fragments.MoviesFragment;
import com.appp34rutiu12.movieboard.fragments.SettingsFragment;
import com.appp34rutiu12.movieboard.fragments.WatchlistFragment;

public class FragmentAdapter extends FragmentStateAdapter {

    public FragmentAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0: return new DashboardFragment();
            case 1: return new MoviesFragment();
            case 2: return new WatchlistFragment();
            case 3: return new SettingsFragment();
            default: return new DashboardFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 4;
    }
}
