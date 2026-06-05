package com.abdiamin77bal.alibaba;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CartActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        // 1. Inisialisasi Komponen Navigasi Utama
        TextView btnBack = findViewById(R.id.btn_back_cart);
        TextView navBeranda = findViewById(R.id.nav_beranda);
        TextView navTroli = findViewById(R.id.nav_troli);

        // 2. 🌟 AKAR MASALAH: Sekarang kita inisialisasi komponen kartu produk agar bisa diubah lewat Java!
        ImageView imgProduct = findViewById(R.id.img_cart_product);
        TextView tvProductTitle = findViewById(R.id.tv_cart_product_title);
        TextView tvProductPrice = findViewById(R.id.tv_cart_product_price);

        // 3. 🎯 TANGKAP DATA: Mengambil data pemicu yang dikirim saat tombol "Tambahkan ke keranjang" diklik
        String itemMasukKeranjang = getIntent().getStringExtra("CART_PRODUK_KEY");

        // 4. ⚙️ LOGIKA INJEKSI DINAMIS: Ubah isi komponen berdasarkan produk yang dikirim
        if (itemMasukKeranjang != null && imgProduct != null && tvProductTitle != null && tvProductPrice != null) {
            switch (itemMasukKeranjang) {
                case "tablet":
                    imgProduct.setImageResource(R.drawable.img_produk_tablet);
                    tvProductTitle.setText("Tablet PC Android Original 11 Inch Dual SIM Card");
                    tvProductPrice.setText("Rp1.045.594 /Buah");
                    break;
                case "keyboard":
                    imgProduct.setImageResource(R.drawable.img_produk_keyboard);
                    tvProductTitle.setText("Casing Keyboard IFacemall Bluetooth Backlight Ultra Slim");
                    tvProductPrice.setText("Rp651.514 /Buah");
                    break;
                case "s25":
                    imgProduct.setImageResource(R.drawable.img_produk_s25_ultra);
                    tvProductTitle.setText("Smartphone S25 Ultra 5G MTK Global Version 16GB");
                    tvProductPrice.setText("Rp3.583.003 /Buah");
                    break;
                case "casing":
                    imgProduct.setImageResource(R.drawable.img_produk_casing_shopee);
                    tvProductTitle.setText("Ponsel s25 ultra 5g dengan Casing Transparan");
                    tvProductPrice.setText("Rp720.202 /Buah");
                    break;
                case "kulkas":
                    imgProduct.setImageResource(R.drawable.img_search_kulkas);
                    tvProductTitle.setText("Kulkas Dua Pintu Snowsea Low Watt Hemat Energi");
                    tvProductPrice.setText("Rp1.171.787 /Buah");
                    break;
                case "ac":
                    imgProduct.setImageResource(R.drawable.img_search_ac);
                    tvProductTitle.setText("Pemanas Dinding 1800W Conditional Air Pendingin Udara");
                    tvProductPrice.setText("Rp100.954 /Buah");
                    break;
                case "mesincuci_besar":
                    imgProduct.setImageResource(R.drawable.img_search_mesincuci_besar);
                    tvProductTitle.setText("Kapasitas Mesin Cuci 12kg Industri Heavy Duty MKN");
                    tvProductPrice.setText("Rp28.843.968 /Buah");
                    break;
                default:
                    // Jika data tidak dikenali atau dibuka langsung tanpa lewat detail produk
                    imgProduct.setImageResource(R.drawable.img_search_mesincuci);
                    tvProductTitle.setText("Mesin Cuci Mini Portabel 9L Lipat Dengan Pengering");
                    tvProductPrice.setText("Rp192.354 /Buah");
                    break;
            }
        } else {
            // Kondisi 5. 🌟 JIKA BARU DIBUKA (Belum nambahin apa-apa), set default ke Mesin Cuci Mini agar tidak kosong
            if (imgProduct != null && tvProductTitle != null && tvProductPrice != null) {
                imgProduct.setImageResource(R.drawable.img_search_mesincuci);
                tvProductTitle.setText("Mesin Cuci Mini Portabel 9L Lipat Dengan Pengering");
                tvProductPrice.setText("Rp192.354 /Buah");
            }
        }

        // ==================== LOGIKA TOMBOL NAVIGASI ====================

        // Tombol Kembali (❮)
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // Klik "🏠 Beranda" -> Kembali ke Beranda Utama
        if (navBeranda != null) {
            navBeranda.setOnClickListener(v -> {
                Intent intent = new Intent(CartActivity.this, GuestHomeActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
            });
        }
    }
}