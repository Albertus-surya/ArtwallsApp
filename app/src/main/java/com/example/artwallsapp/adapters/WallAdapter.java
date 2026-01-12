package com.example.artwallsapp.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView; // Tambahan untuk Title
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;

import com.example.artwallsapp.DetailActivity;
import com.example.artwallsapp.R;
import com.example.artwallsapp.models.WallpaperModel;

import java.util.ArrayList;

public class WallAdapter extends RecyclerView.Adapter<WallAdapter.ViewHolder> {

    Context context;
    ArrayList<WallpaperModel> list;
    String type; // "wall" atau "icon"

    public WallAdapter(Context context, ArrayList<WallpaperModel> list, String type) {
        this.context = context;
        this.list = list;
        this.type = type;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_wallpaper, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        WallpaperModel model = list.get(position);

        // Load Gambar
        Glide.with(context).load(model.getLinkUrl()).into(holder.imageView);

        // (Opsional) Load Judul & Kategori ke TextView di item_wallpaper
        // Karena di XML kamu ada TextView title dan category, kita isi sekalian biar bagus
        if (holder.tvTitle != null) holder.tvTitle.setText(model.getTitle());
        if (holder.tvCategory != null) holder.tvCategory.setText(model.getCategory());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailActivity.class);
            // KIRIM DATA UTUH (Serializable)
            intent.putExtra("data_wall", model);
            // Kirim Tipe
            intent.putExtra("TYPE", type);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView tvTitle, tvCategory; // Tambahan

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            // PERBAIKAN UTAMA: ID diganti jadi img_wallpaper sesuai XML kamu
            imageView = itemView.findViewById(R.id.img_wallpaper);

            // Inisialisasi textview juga (sesuai XML kamu)
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvCategory = itemView.findViewById(R.id.tv_category);
        }
    }
}