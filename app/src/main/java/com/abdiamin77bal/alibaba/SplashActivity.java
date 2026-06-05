package com.abdiamin77bal.alibaba;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        ImageView imgUrlLogoSplash = findViewById(R.id.img_url_logo_splash);

        // 🌟 Skenario load logo via network Anda tetap berjalan di sini jika ada:
        // Glide.with(this).load("URL_LOGO").into(imgUrlLogoSplash);

        // Kunci Delay Taktis: Menahan layar Splash selama 3000ms (3 detik)
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            // Setelah 3 detik, otomatis melompat ke Landing Page utama
            Intent intent = new Intent(SplashActivity.this, LandingActivity.class);
            startActivity(intent);
            finish(); // Hancurkan Splash agar ketika di-back tidak kembali ke sini
        }, 3000);
    }
}