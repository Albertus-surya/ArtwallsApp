package com.example.artwallsapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.SwitchCompat;
import com.bumptech.glide.Glide;

public class SettingsActivity extends AppCompatActivity {

    SwitchCompat switchDarkMode;
    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Setup Shared Preferences
        sharedPreferences = getSharedPreferences("AppSettings", MODE_PRIVATE);
        boolean isDark = sharedPreferences.getBoolean("isDarkMode", false);

        // Pasang Layout
        setContentView(R.layout.activity_settings);

        // 1. TOMBOL BACK
        ImageView btnBack = findViewById(R.id.btn_back_settings);
        btnBack.setOnClickListener(v -> finish());

        // 2. LOGIKA SWITCH DARK MODE
        switchDarkMode = findViewById(R.id.switch_dark_mode);
        switchDarkMode.setChecked(isDark); // Set posisi switch sesuai simpanan

        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            if (isChecked) {
                // User minta GELAP
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                editor.putBoolean("isDarkMode", true);
            } else {
                // User minta TERANG
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                editor.putBoolean("isDarkMode", false);
            }
            editor.apply(); // Simpan permanen
        });

        // 3. LOGIKA HAPUS CACHE
        TextView btnClearCache = findViewById(R.id.btn_clear_cache);
        btnClearCache.setOnClickListener(v -> {
            Toast.makeText(this, "Membersihkan sampah...", Toast.LENGTH_SHORT).show();

            new Thread(() -> {
                Glide.get(getApplicationContext()).clearDiskCache();
                new Handler(Looper.getMainLooper()).post(() -> {
                    Glide.get(getApplicationContext()).clearMemory();
                    Toast.makeText(SettingsActivity.this, "Cache Bersih! Memori Lega.", Toast.LENGTH_LONG).show();
                });
            }).start();
        });

        // 4. LOGIKA PRIVACY POLICY
        TextView btnPrivacy = findViewById(R.id.btn_privacy);
        btnPrivacy.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Privacy Policy")
                    .setMessage("Aplikasi ArtWalls menghormati privasi Anda.\n\n" +
                            "1. Kami TIDAK mengambil data pribadi, kontak, atau lokasi Anda.\n" +
                            "2. Internet hanya digunakan untuk memuat gambar.\n" +
                            "3. Data Favorit disimpan aman di dalam HP Anda sendiri.")
                    .setPositiveButton("OK", null)
                    .show();
        });

        // 5. TOMBOL MENUJU ABOUT
        TextView btnAbout = findViewById(R.id.btn_about_menu);
        btnAbout.setOnClickListener(v -> {
            startActivity(new Intent(SettingsActivity.this, AboutActivity.class));
        });
    }
}