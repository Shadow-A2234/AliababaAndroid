package com.abdiamin77bal.alibaba;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class LoginFormActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_form);

        TextView btnBack = findViewById(R.id.btn_back_form);
        Button btnLanjutkanSubmit = findViewById(R.id.btn_login_submit);
        TextView tvGoToRegister = findViewById(R.id.tv_go_to_register);

        // Tombol Silang (✕) untuk menutup form
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // Tombol Lanjutkan Oranye Lembut -> Masuk ke Guest Home
        if (btnLanjutkanSubmit != null) {
            btnLanjutkanSubmit.setOnClickListener(v -> {
                Intent intent = new Intent(LoginFormActivity.this, GuestHomeActivity.class);
                startActivity(intent);
            });
        }

        // 🌟 PERBAIKAN: Teks "Member baru? Buat akun" -> Sekarang langsung meluncur ke RegisterActivity!
        if (tvGoToRegister != null) {
            tvGoToRegister.setOnClickListener(v -> {
                Intent intent = new Intent(LoginFormActivity.this, RegisterActivity.class);
                startActivity(intent); // Langsung buka halaman daftar tanpa finish() agar bisa di-back balik ke sini
            });
        }
    }
}