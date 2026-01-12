package com.example.artwallsapp.fragments;

import android.content.Intent; // PENTING: Import ini
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.artwallsapp.AboutActivity; // Pastikan AboutActivity sudah dibuat
import com.example.artwallsapp.R;
import com.example.artwallsapp.adapters.WallAdapter;
import com.example.artwallsapp.models.WallpaperModel;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;

public class IconsFragment extends Fragment {

    RecyclerView recyclerView;
    WallAdapter adapter;

    ArrayList<WallpaperModel> displayList;
    ArrayList<WallpaperModel> originalList;

    DatabaseReference databaseReference;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_icons, container, false);

        // 1. SETUP TOMBOL SEARCH
        ImageView btnSearch = view.findViewById(R.id.btn_search_icons);
        btnSearch.setOnClickListener(v -> {
            SearchFragment searchFragment = new SearchFragment();
            Bundle bundle = new Bundle();
            bundle.putString("target_node", "Icons");
            bundle.putString("adapter_type", "icon");
            searchFragment.setArguments(bundle);

            FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
            transaction.replace(R.id.fragment_container, searchFragment);
            transaction.addToBackStack(null);
            transaction.commit();
        });

        // === 2. SETUP TOMBOL SETTINGS (BARU) ===
        // Pastikan di XML sudah ada android:id="@+id/btn_settings_icons"
        ImageView btnSettings = view.findViewById(R.id.btn_settings_icons);
        btnSettings.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), AboutActivity.class);
            startActivity(intent);
        });
        // =======================================

        // 3. SETUP FILTER
        TextView btnAll = view.findViewById(R.id.filter_all_icons);
        TextView btnAnime = view.findViewById(R.id.filter_anime);
        TextView btnJapan = view.findViewById(R.id.filter_japan);
        TextView btnMinimalist = view.findViewById(R.id.filter_minimalist);

        btnAll.setOnClickListener(v -> filterData("All"));
        btnAnime.setOnClickListener(v -> filterData("Anime"));
        btnJapan.setOnClickListener(v -> filterData("Japan"));
        btnMinimalist.setOnClickListener(v -> filterData("Minimalist"));

        // 4. SETUP RECYCLERVIEW
        recyclerView = view.findViewById(R.id.rv_icons);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));

        displayList = new ArrayList<>();
        originalList = new ArrayList<>();

        adapter = new WallAdapter(getContext(), displayList, "icon");
        recyclerView.setAdapter(adapter);

        // 5. AMBIL DATA
        databaseReference = FirebaseDatabase.getInstance().getReference("Icons");
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                displayList.clear();
                originalList.clear();
                for (DataSnapshot data : snapshot.getChildren()) {
                    WallpaperModel model = data.getValue(WallpaperModel.class);
                    displayList.add(model);
                    originalList.add(model);
                }
                adapter.notifyDataSetChanged();
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });

        return view;
    }

    private void filterData(String category) {
        displayList.clear();
        if (category.equals("All")) {
            displayList.addAll(originalList);
        } else {
            for (WallpaperModel item : originalList) {
                if (item.getCategory().toLowerCase().contains(category.toLowerCase())) {
                    displayList.add(item);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }
}