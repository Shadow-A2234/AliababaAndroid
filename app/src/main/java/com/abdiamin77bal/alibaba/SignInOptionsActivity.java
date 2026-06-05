package com.abdiamin77bal.alibaba;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class SignInOptionsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in_options);

        // ⚠️ Sesuaikan ID di bawah ini dengan nama ID tombol di XML activity_sign_in_options Anda
        Button btnGoogle = findViewById(R.id.btn_google);
        Button btnFacebook = findViewById(R.id.btn_facebook);
        Button btnEmail = findViewById(R.id.btn_email);

        // Sosmed langsung tembus bypass ke Guest Home
        btnGoogle.setOnClickListener(v -> {
            Intent intent = new Intent(SignInOptionsActivity.this, GuestHomeActivity.class);
            startActivity(intent);
        });

        btnFacebook.setOnClickListener(v -> {
            Intent intent = new Intent(SignInOptionsActivity.this, GuestHomeActivity.class);
            startActivity(intent);
        });

        // Email dilempar ke Form Isian Detail yang baru
        btnEmail.setOnClickListener(v -> {
            Intent intent = new Intent(SignInOptionsActivity.this, LoginFormActivity.class);
            startActivity(intent);
        });
    }
}