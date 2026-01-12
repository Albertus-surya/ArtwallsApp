package com.example.artwallsapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        // 1. Tombol Back
        ImageView btnBack = findViewById(R.id.btn_back_about);
        btnBack.setOnClickListener(v -> {
            // Menutup activity ini dan kembali ke halaman sebelumnya
            finish();
        });

        // 2. Klik Link GitHub (Opsional: Membuka browser)
        TextView tvGithub = findViewById(R.id.tv_github_link);
        tvGithub.setOnClickListener(v -> {
            String url = "https://github.com/Albertus-surya";
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);
        });
    }
}