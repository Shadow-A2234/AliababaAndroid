package com.abdiamin77bal.alibaba;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register); // 🌟 Menghubungkan ke XML asli Anda

        // Inisialisasi komponen berdasarkan ID XML asli Anda
        TextView btnCloseReg = findViewById(R.id.btn_close_reg);
        Button btnSelesai = findViewById(R.id.btn_selesai);
        TextView tvLinkMasuk = findViewById(R.id.tv_link_masuk);
        CheckBox cbAgree1 = findViewById(R.id.cb_agree1);
        CheckBox cbAgree2 = findViewById(R.id.cb_agree2);

        // 1. Klik Tombol Close (✕) -> Menutup halaman pendaftaran balik ke sebelumnya
        if (btnCloseReg != null) {
            btnCloseReg.setOnClickListener(v -> finish());
        }

        // 2. Klik Tautan "Masuk" di paling bawah -> Kembali ke halaman LoginFormActivity
        if (tvLinkMasuk != null) {
            tvLinkMasuk.setOnClickListener(v -> finish());
        }

        // 3. Klik Tombol Utama "Selesai" -> Validasi Checkbox ketentuan hukum sebelum tembus ke Beranda
        if (btnSelesai != null) {
            btnSelesai.setOnClickListener(v -> {
                // Pastikan user menyetujui ketentuan hukum Alibaba
                if (cbAgree1 != null && cbAgree2 != null && (!cbAgree1.isChecked() || !cbAgree2.isChecked())) {
                    Toast.makeText(RegisterActivity.this, "Anda harus menyetujui seluruh ketentuan untuk melanjutkan", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Jika semua aman, munculkan notifikasi sukses lalu mendarat dengan gagah ke Guest Home!
                Toast.makeText(RegisterActivity.this, "Pendaftaran Akun Sukses!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(RegisterActivity.this, GuestHomeActivity.class);

                // Hancurkan tumpukan halaman lama agar sistem bersih saat menembus Beranda
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
            });
        }
    }
}