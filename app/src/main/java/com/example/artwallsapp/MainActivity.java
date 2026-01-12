package com.example.artwallsapp;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog; // Import untuk Dialog
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.example.artwallsapp.fragments.FavoritesFragment;
import com.example.artwallsapp.fragments.IconsFragment;
import com.example.artwallsapp.fragments.WallpaperFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // --- 1. CEK INTERNET (BARU) ---
        // Kode ini akan jalan pertama kali saat aplikasi dibuka
        if (!isInternetConnected()) {
            tampilkanDialogNoInternet();
        }
        // ------------------------------

        BottomNavigationView bottomNav = findViewById(R.id.bottom_nav);

        // 2. WAJIB ADA: Agar pas dibuka langsung muncul Wallpaper
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new WallpaperFragment())
                    .commit();
        }

        // 3. WAJIB ADA: Logika ganti halaman saat tombol diklik
        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int itemId = item.getItemId();

            // Cek tombol mana yang diklik
            if (itemId == R.id.nav_wall) {
                selectedFragment = new WallpaperFragment();
            } else if (itemId == R.id.nav_icons) {
                selectedFragment = new IconsFragment();
            } else if (itemId == R.id.nav_fav) {
                selectedFragment = new FavoritesFragment();
            }

            // Eksekusi pergantian halaman
            if (selectedFragment != null) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment)
                        .commit();
            }
            return true;
        });
    }

    // --- FUNGSI TAMBAHAN 1: Cek Status Internet ---
    private boolean isInternetConnected() {
        ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
        return activeNetwork != null && activeNetwork.isConnected();
    }

    // --- FUNGSI TAMBAHAN 2: Tampilkan Pesan Error ---
    private void tampilkanDialogNoInternet() {
        new AlertDialog.Builder(this)
                .setTitle("Tidak Ada Koneksi")
                .setMessage("Aplikasi ini membutuhkan internet untuk memuat gambar. Mohon periksa koneksi Anda.")
                .setCancelable(false) // User tidak bisa tutup dialog kecuali klik tombol
                .setPositiveButton("Coba Lagi", (dialog, which) -> {
                    // Cek lagi pas tombol ditekan
                    if (isInternetConnected()) {
                        dialog.dismiss(); // Tutup dialog
                        // Refresh fragment biar gambar muncul
                        getSupportFragmentManager().beginTransaction()
                                .replace(R.id.fragment_container, new WallpaperFragment())
                                .commit();
                    } else {
                        tampilkanDialogNoInternet(); // Munculin lagi kalau masih mati
                    }
                })
                .setNegativeButton("Keluar", (dialog, which) -> {
                    finish(); // Tutup aplikasi
                })
                .show();
    }
}