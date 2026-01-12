package com.example.artwallsapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Tahan layar selama 2000 milidetik (2 detik), lalu pindah ke MainActivity
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Pindah ke Halaman Utama
                Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                startActivity(intent);

                // Hapus SplashActivity agar tidak bisa di-back
                finish();
            }
        }, 2000); // Angka 2000 artinya 2 detik
    }
}