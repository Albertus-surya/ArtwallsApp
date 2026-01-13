package com.example.artwallsapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.example.artwallsapp.R;

public class HomeFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Icon Search
        ImageView btnSearchWallpaper = view.findViewById(R.id.btn_search_wallpaper);
        ImageView btnSearchIcons = view.findViewById(R.id.btn_search_icons);

        // aksi saat diklik
        btnSearchWallpaper.setOnClickListener(v -> openSearchPage());
        btnSearchIcons.setOnClickListener(v -> openSearchPage());

        return view;
    }

    private void openSearchPage() {
        // Logika berpindah Fragment
        SearchFragment searchFragment = new SearchFragment();
        FragmentTransaction transaction = getParentFragmentManager().beginTransaction();

        transaction.replace(R.id.fragment_container, searchFragment);
        transaction.addToBackStack(null); // Agar bisa di-back
        transaction.commit();
    }
}