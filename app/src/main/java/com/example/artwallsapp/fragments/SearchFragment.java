package com.example.artwallsapp.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.artwallsapp.R;
import com.example.artwallsapp.adapters.WallAdapter;
import com.example.artwallsapp.models.WallpaperModel;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;

public class SearchFragment extends Fragment {

    RecyclerView recyclerView;
    EditText etSearch;
    WallAdapter adapter;
    ArrayList<WallpaperModel> allList;
    ArrayList<WallpaperModel> filterList;

    String searchNode = "Wallpapers";
    String adapterType = "wall";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_search, container, false);

        if (getArguments() != null) {
            searchNode = getArguments().getString("target_node");
            adapterType = getArguments().getString("adapter_type");
        }

        etSearch = view.findViewById(R.id.et_search);
        recyclerView = view.findViewById(R.id.rv_search);

        recyclerView.setHasFixedSize(true);
        int spanCount = searchNode.equals("Icons") ? 3 : 2;
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), spanCount));

        allList = new ArrayList<>();
        filterList = new ArrayList<>();

        adapter = new WallAdapter(getContext(), filterList, adapterType);
        recyclerView.setAdapter(adapter);

        loadData(searchNode);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filter(s.toString());
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        return view;
    }

    private void loadData(String nodeName) {
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference(nodeName);

        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                allList.clear();
                for (DataSnapshot data : snapshot.getChildren()) {
                    WallpaperModel model = data.getValue(WallpaperModel.class);
                    if (model != null) {
                        // PENTING: SIMPAN KEY AGAR BISA SHARE DARI HASIL SEARCH
                        model.setKey(data.getKey());
                        allList.add(model);
                    }
                }
                filterList.clear();
                filterList.addAll(allList);
                adapter.notifyDataSetChanged();
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }

    // --- FUNGSI FILTER ANTI CRASH ---
    private void filter(String text) {
        filterList.clear();

        // Cek data kosong
        if (allList == null) return;

        if (text.isEmpty()) {
            filterList.addAll(allList);
        } else {
            String query = text.toLowerCase();
            for (WallpaperModel item : allList) {
                // AMBIL STRING DENGAN AMAN (Kalo null dianggap string kosong "")
                String title = item.getTitle() != null ? item.getTitle().toLowerCase() : "";
                String category = item.getCategory() != null ? item.getCategory().toLowerCase() : "";

                // Cek apakah Judul ATAU Kategori cocok
                if (title.contains(query) || category.contains(query)) {
                    filterList.add(item);
                }
            }
        }

        if (adapter != null) adapter.notifyDataSetChanged();
    }
}