package com.abdiamin77bal.alibaba;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class GuestHomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guest_home);

        // Inisialisasi tombol produk baris 1 & baris 2 dari XML Final
        LinearLayout itemTablet = findViewById(R.id.item_produk_tablet);
        LinearLayout itemKeyboard = findViewById(R.id.item_produk_keyboard);
        LinearLayout itemS25 = findViewById(R.id.item_produk_s25);
        LinearLayout itemCasing = findViewById(R.id.item_produk_casing);

        // Inisialisasi area Search Bar atas
        LinearLayout searchBar = findViewById(R.id.layout_top_header);

        // 🌟 TAMBAHAN: Inisialisasi Menu Troli di Bottom Nav Beranda (Cek XML Anda, TextView ke-4 biasanya Troli)
        // Kita bisa menembak layout_bottom_nav untuk mendeteksi struktur jika tidak ada ID spesifik,
        // tapi jalan pintas paling amannya adalah mendeteksi klik teks Troli jika Anda menambahkan ID di XML Beranda.
        // Untuk demo instan yang aman, kita cari pembungkus Nav Bawahnya.
        LinearLayout bottomNav = findViewById(R.id.layout_bottom_nav);
        if (bottomNav != null) {
            // TextView ke-4 di baris navigasi bawah adalah "Troli"
            TextView btnNavTroli = (TextView) bottomNav.getChildAt(3);
            if (btnNavTroli != null) {
                btnNavTroli.setOnClickListener(v -> {
                    Intent intent = new Intent(GuestHomeActivity.this, CartActivity.class);
                    startActivity(intent);
                });
            }
        }

        // 🎯 AKSI KLIK: Klik Kolom Cari -> Meluncur ke Halaman Hasil Pencarian Elektronik
        if (searchBar != null) {
            searchBar.setOnClickListener(v -> {
                Intent intent = new Intent(GuestHomeActivity.this, SearchResultActivity.class);
                startActivity(intent);
            });
        }

        // 🎯 AKSI KLIK: Klik Produk Tablet -> Kirim sinyal "tablet" ke halaman Detail
        if (itemTablet != null) {
            itemTablet.setOnClickListener(v -> {
                Intent intent = new Intent(GuestHomeActivity.this, ProductDetailActivity.class);
                intent.putExtra("PRODUK_KEY", "tablet");
                startActivity(intent);
            });
        }

        // 🎯 AKSI KLIK: Klik Produk Keyboard -> Kirim sinyal "keyboard" ke halaman Detail
        if (itemKeyboard != null) {
            itemKeyboard.setOnClickListener(v -> {
                Intent intent = new Intent(GuestHomeActivity.this, ProductDetailActivity.class);
                intent.putExtra("PRODUK_KEY", "keyboard");
                startActivity(intent);
            });
        }

        // 🎯 AKSI KLIK: Klik Produk S25 Ultra -> Kirim sinyal "s25" ke halaman Detail
        if (itemS25 != null) {
            itemS25.setOnClickListener(v -> {
                Intent intent = new Intent(GuestHomeActivity.this, ProductDetailActivity.class);
                intent.putExtra("PRODUK_KEY", "s25");
                startActivity(intent);
            });
        }

        // 🎯 AKSI KLIK: Klik Produk Casing -> Kirim sinyal "casing" ke halaman Detail
        if (itemCasing != null) {
            itemCasing.setOnClickListener(v -> {
                Intent intent = new Intent(GuestHomeActivity.this, ProductDetailActivity.class);
                intent.putExtra("PRODUK_KEY", "casing");
                startActivity(intent);
            });
        }
    }
}