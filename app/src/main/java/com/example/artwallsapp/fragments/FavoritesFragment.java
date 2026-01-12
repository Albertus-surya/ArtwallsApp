package com.example.artwallsapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.artwallsapp.FavDB;
import com.example.artwallsapp.R;
import com.example.artwallsapp.adapters.WallAdapter;
import com.example.artwallsapp.models.WallpaperModel;

import java.util.ArrayList;

public class FavoritesFragment extends Fragment {

    RecyclerView recyclerView;
    TextView tvEmpty;
    WallAdapter adapter;
    ArrayList<WallpaperModel> favList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_favorites, container, false);

        recyclerView = view.findViewById(R.id.rv_favorites);
        tvEmpty = view.findViewById(R.id.tv_empty);

        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));

        loadData();

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {
        if (getContext() != null) {
            favList = FavDB.getFavList(getContext());

            if (favList.isEmpty()) {
                tvEmpty.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
            } else {
                tvEmpty.setVisibility(View.GONE);
                recyclerView.setVisibility(View.VISIBLE);

                // --- PERBAIKAN DISINI ---
                // Tambahkan parameter "wall" agar tombol di Detail jadi "SET WALLPAPER"
                adapter = new WallAdapter(getContext(), favList, "wall");

                recyclerView.setAdapter(adapter);
            }
        }
    }
}