package com.example.artwallsapp;

import android.app.WallpaperManager;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat; // PENTING: Untuk ambil warna pintar

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.example.artwallsapp.models.WallpaperModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder; // PENTING: Dialog agar support Dark Mode
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.io.IOException;

public class DetailActivity extends AppCompatActivity {

    ImageView imgDetail;
    TextView tvTitle, tvDesc;
    Button btnAction;
    ImageButton btnBack, btnFav, btnShare;

    String imageUrl = "";
    String title = "";
    String type = "";
    Bitmap bitmapToSet;
    boolean isFavorite = false;
    WallpaperModel currentModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Inisialisasi View
        imgDetail = findViewById(R.id.img_detail);
        tvTitle = findViewById(R.id.tv_detail_title);
        tvDesc = findViewById(R.id.tv_description);
        btnAction = findViewById(R.id.btn_use);
        btnBack = findViewById(R.id.btn_back);
        btnFav = findViewById(R.id.btn_fav_detail);
        btnShare = findViewById(R.id.btn_share);

        // Ambil Intent
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }

        Uri dataLink = intent.getData();

        if (dataLink != null) {
            // DIBUKA DARI LINK SHARE
            String idTarget = dataLink.getQueryParameter("id");
            if (idTarget != null) loadDataFromFirebase(idTarget);
        } else {
            // DIBUKA DARI APLIKASI
            if (intent.hasExtra("data_wall")) {
                currentModel = (WallpaperModel) intent.getSerializableExtra("data_wall");
            }

            if (currentModel != null) {
                setupTampilan(currentModel);
            }
        }

        // Logic Tombol Share
        if (btnShare != null) {
            btnShare.setOnClickListener(v -> {
                if (currentModel != null && currentModel.getKey() != null) {
                    String deepLink = "https://artwalls.app/share?id=" + currentModel.getKey();
                    String pesan = "Cek wallpaper keren ini: " + currentModel.getTitle() + "\n" + deepLink;

                    Intent shareIntent = new Intent(Intent.ACTION_SEND);
                    shareIntent.setType("text/plain");
                    shareIntent.putExtra(Intent.EXTRA_TEXT, pesan);
                    startActivity(Intent.createChooser(shareIntent, "Bagikan..."));
                } else {
                    Toast.makeText(this, "Link belum siap", Toast.LENGTH_SHORT).show();
                }
            });
        }

        // Logic Back
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }
    }

    private void setupTampilan(WallpaperModel model) {
        this.currentModel = model;

        // Cek Null Safety
        this.imageUrl = (model.getLinkUrl() != null) ? model.getLinkUrl() : "";
        this.title = (model.getTitle() != null) ? model.getTitle() : "Unknown";
        String category = (model.getCategory() != null) ? model.getCategory() : "General";

        if (getIntent().hasExtra("TYPE")) {
            this.type = getIntent().getStringExtra("TYPE");
        } else {
            this.type = "wall";
        }

        tvTitle.setText(title);

        String deskripsi = "Kategori: " + category + "\n\n" +
                "Nikmati wallpaper '" + title + "' berkualitas tinggi ini.";
        tvDesc.setText(deskripsi);

        setupActionButton();
        setupFavoriteButton();

        if (!imageUrl.isEmpty()) {
            Glide.with(this).asBitmap().load(imageUrl).into(new CustomTarget<Bitmap>() {
                @Override
                public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                    imgDetail.setImageBitmap(resource);
                    bitmapToSet = resource;
                }
                @Override
                public void onLoadCleared(@Nullable Drawable placeholder) {}
            });
        }
    }

    // --- PERBAIKAN DI SINI (AGAR TOMBOL TIDAK KOTAK) ---
    private void setupActionButton() {
        if ("icon".equals(type)) {
            btnAction.setText("COMING SOON");
            // HAPUS setBackgroundColor(Color.GRAY)
            // Ganti dengan setEnabled(false) -> Otomatis jadi abu-abu dan tidak bisa diklik
            btnAction.setEnabled(false);
            btnAction.setAlpha(0.5f); // Setengah transparan

            btnAction.setOnClickListener(v ->
                    Toast.makeText(this, "Fitur ini sedang dikembangkan!", Toast.LENGTH_SHORT).show()
            );
        } else {
            btnAction.setText("SET WALLPAPER");
            // HAPUS setBackgroundColor(Color.BLACK)
            // Biarkan XML yang mengatur warna dan bentuknya

            btnAction.setOnClickListener(v -> {
                if (bitmapToSet != null) showSetWallpaperDialog();
                else Toast.makeText(this, "Tunggu gambar selesai dimuat...", Toast.LENGTH_SHORT).show();
            });
        }
    }

    // --- PERBAIKAN LOGIKA FAVORITE (Agar ikon terlihat di Dark Mode) ---
    private void setupFavoriteButton() {
        if (imageUrl == null || imageUrl.isEmpty()) return;

        // AMBIL WARNA DARI XML (btn_content)
        // Hitam saat LightMode, Putih saat DarkMode
        int defaultColor = ContextCompat.getColor(this, R.color.btn_content);

        try {
            if (FavDB.isFav(this, imageUrl)) {
                isFavorite = true;
                btnFav.setColorFilter(Color.RED);
            } else {
                isFavorite = false;
                // Gunakan defaultColor, JANGAN Color.WHITE
                btnFav.setColorFilter(defaultColor);
            }

            btnFav.setOnClickListener(v -> {
                if (isFavorite) {
                    FavDB.removeFav(this, imageUrl);
                    btnFav.setColorFilter(defaultColor); // Balik ke warna tema
                    isFavorite = false;
                } else {
                    FavDB.addFav(this, currentModel);
                    btnFav.setColorFilter(Color.RED);
                    isFavorite = true;
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadDataFromFirebase(String keyId) {
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("Wallpapers").child(keyId);
        ref.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    WallpaperModel model = snapshot.getValue(WallpaperModel.class);
                    if (model != null) {
                        model.setKey(snapshot.getKey());
                        getIntent().putExtra("TYPE", "wall");
                        setupTampilan(model);
                    }
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }

    // --- PERBAIKAN DIALOG (AGAR GELAP SAAT DARK MODE) ---
    private void showSetWallpaperDialog() {
        String[] options = {"Home Screen", "Lock Screen", "Home & Lock Screen"};

        // Ganti AlertDialog jadi MaterialAlertDialogBuilder
        MaterialAlertDialogBuilder builder = new MaterialAlertDialogBuilder(this);
        builder.setTitle("Set Wallpaper As");
        builder.setItems(options, (dialog, which) -> {
            WallpaperManager wm = WallpaperManager.getInstance(getApplicationContext());
            try {
                if (which == 0) wm.setBitmap(bitmapToSet, null, true, WallpaperManager.FLAG_SYSTEM);
                else if (which == 1) wm.setBitmap(bitmapToSet, null, true, WallpaperManager.FLAG_LOCK);
                else wm.setBitmap(bitmapToSet);
                Toast.makeText(this, "Berhasil Terpasang!", Toast.LENGTH_SHORT).show();
            } catch (IOException e) { e.printStackTrace(); }
        });
        builder.show();
    }
}