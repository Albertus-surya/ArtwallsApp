package com.example.artwallsapp.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.artwallsapp.AboutActivity;
import com.example.artwallsapp.R;
import com.example.artwallsapp.adapters.WallAdapter;
import com.example.artwallsapp.models.WallpaperModel;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;

public class WallpaperFragment extends Fragment {

    RecyclerView recyclerView;
    WallAdapter adapter;
    ArrayList<WallpaperModel> displayList;
    ArrayList<WallpaperModel> originalList;
    DatabaseReference databaseReference;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_wallpaper, container, false);

        // SEARCH
        ImageView btnSearch = view.findViewById(R.id.btn_search_wallpaper);
        btnSearch.setOnClickListener(v -> {
            SearchFragment searchFragment = new SearchFragment();
            Bundle bundle = new Bundle();
            bundle.putString("target_node", "Wallpapers");
            bundle.putString("adapter_type", "wall");
            searchFragment.setArguments(bundle);
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, searchFragment)
                    .addToBackStack(null).commit();
        });

        // SETTINGS
        ImageView btnSettings = view.findViewById(R.id.btn_settings_wallpaper);
        if (btnSettings != null) {
            btnSettings.setOnClickListener(v -> {
                Intent intent = new Intent(getContext(), AboutActivity.class);
                startActivity(intent);
            });
        }

        // FILTER BUTTONS
        TextView btnAll = view.findViewById(R.id.filter_all);
        TextView btnNatural = view.findViewById(R.id.filter_natural);
        TextView btnBlack = view.findViewById(R.id.filter_black);
        TextView btnAesthetic = view.findViewById(R.id.filter_aesthetic);

        btnAll.setOnClickListener(v -> filterData("All"));
        btnNatural.setOnClickListener(v -> filterData("Natural"));
        btnBlack.setOnClickListener(v -> filterData("Black"));
        btnAesthetic.setOnClickListener(v -> filterData("Aesthetic"));

        // RECYCLERVIEW SETUP
        recyclerView = view.findViewById(R.id.rv_wallpaper);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));

        displayList = new ArrayList<>();
        originalList = new ArrayList<>();
        adapter = new WallAdapter(getContext(), displayList, "wall");
        recyclerView.setAdapter(adapter);

        // FIREBASE DATA
        databaseReference = FirebaseDatabase.getInstance().getReference("Wallpapers");
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                displayList.clear();
                originalList.clear();
                for (DataSnapshot data : snapshot.getChildren()) {
                    WallpaperModel model = data.getValue(WallpaperModel.class);
                    if (model != null) {
                        model.setKey(data.getKey()); // PENTING BUAT SHARE
                        originalList.add(model);
                        displayList.add(model);
                    }
                }
                adapter.notifyDataSetChanged();
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });

        return view;
    }

    // --- FUNGSI FILTER YANG SUDAH DIPERBAIKI ---
    private void filterData(String category) {
        displayList.clear();

        // Cek jika originalList belum siap
        if (originalList == null) return;

        if (category.equals("All")) {
            displayList.addAll(originalList);
        } else {
            for (WallpaperModel item : originalList) {
                // AMBIL KATEGORI DENGAN AMAN
                String cat = item.getCategory();

                // CEK: Kalau tidak null, baru diproses
                if (cat != null && cat.toLowerCase().contains(category.toLowerCase())) {
                    displayList.add(item);
                }
            }
        }

        if (adapter != null) adapter.notifyDataSetChanged();
    }
}