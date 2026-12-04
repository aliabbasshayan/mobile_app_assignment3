package com.example.myapplication;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class TabPagerAdapter extends FragmentStateAdapter {

    public TabPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new CourseListFragment();
            case 1:
                return new NewsFragment();
            case 2:
                return new SettingsFragment();
            default:
                return new CourseListFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
