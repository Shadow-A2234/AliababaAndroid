package com.abdiamin77bal.alibaba;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        // Inisialisasi Komponen Detil
        ImageView imgMain = findViewById(R.id.img_main_detail);
        TextView tvTitle = findViewById(R.id.tv_detail_title);
        TextView tvPrice = findViewById(R.id.tv_detail_price);
        TextView tvMoq = findViewById(R.id.tv_detail_moq);
        TextView tvCompany = findViewById(R.id.tv_detail_company);

        TextView btnBack = findViewById(R.id.btn_back_detail);
        TextView btnAddToCart = findViewById(R.id.btn_add_to_cart);

        // Tangkap kode pemicu kiriman dari Beranda / Pencarian
        String jenisProduk = getIntent().getStringExtra("PRODUK_KEY");

        // SYSTEM INJEKSI DATA DINAMIS
        if (jenisProduk != null) {
            switch (jenisProduk) {
                case "tablet":
                    imgMain.setImageResource(R.drawable.img_produk_tablet);
                    tvTitle.setText("Tablet PC Android Original 11 Inch Dual SIM Card High Performance");
                    tvPrice.setText("Rp1.045.594");
                    tvMoq.setText("MOQ: 10 | 120 terjual");
                    tvCompany.setText("10 thn • CN · Shenzhen Tech Ltd");
                    break;
                case "keyboard":
                    imgMain.setImageResource(R.drawable.img_produk_keyboard);
                    tvTitle.setText("Casing Keyboard IFacemall Bluetooth Backlight Ultra Slim");
                    tvPrice.setText("Rp651.514");
                    tvMoq.setText("MOQ: 5 | 88 terjual");
                    tvCompany.setText("3 thn • CN · iFacemall Official");
                    break;
                case "s25":
                    imgMain.setImageResource(R.drawable.img_produk_s25_ultra);
                    tvTitle.setText("Smartphone S25 Ultra 5G MTK Global Version 16GB 512GB");
                    tvPrice.setText("Rp3.583.003");
                    tvMoq.setText("MOQ: 1 | 450 terjual");
                    tvCompany.setText("20 thn • CN · Samsung Global Market");
                    break;
                case "casing":
                    imgMain.setImageResource(R.drawable.img_produk_casing_shopee);
                    tvTitle.setText("Ponsel s25 ultra 5g dengan Casing Transparan Anti Drop");
                    tvPrice.setText("Rp720.202");
                    tvMoq.setText("MOQ: 20 | 1.2K terjual");
                    tvCompany.setText("1 thn • CN · Yiwu Electronic Co.");
                    break;
                case "kulkas":
                    imgMain.setImageResource(R.drawable.img_search_kulkas);
                    tvTitle.setText("Kulkas Dua Pintu Snowsea Low Watt Hemat Energi 220V");
                    tvPrice.setText("Rp1.171.787");
                    tvMoq.setText("MOQ: 2 | 15 terjual");
                    tvCompany.setText("6 thn • CN · Snowsea Appliance");
                    break;
                case "ac":
                    imgMain.setImageResource(R.drawable.img_search_ac);
                    tvTitle.setText("Pemanas Dinding 1800W Conditional Air Pendingin Udara");
                    tvPrice.setText("Rp100.954");
                    tvMoq.setText("MOQ: 1 | 99 terjual");
                    tvCompany.setText("5 thn • CN · SmartHome AC");
                    break;
                case "mesincuci_besar":
                    imgMain.setImageResource(R.drawable.img_search_mesincuci_besar);
                    tvTitle.setText("Kapasitas Mesin Cuci 12kg Industri Heavy Duty MKN");
                    tvPrice.setText("Rp28.843.968");
                    tvMoq.setText("MOQ: 1 | 4 terjual");
                    tvCompany.setText("12 thn • CN · MKN Machine Industry");
                    break;
                default:
                    // Default balik ke Mesin Cuci Mini jika tidak ada key cocok
                    imgMain.setImageResource(R.drawable.img_search_mesincuci);
                    tvTitle.setText("Mesin Cuci Mini Portabel 9L Mesin Cuci Mini Portabel Otomatis");
                    tvPrice.setText("Rp192.354");
                    tvMoq.setText("MOQ: 4 | 31 terjual");
                    tvCompany.setText("20 thn • CN · Ningbo Haozhushou Commodity");
                    break;
            }
        }

        if (btnBack != null) btnBack.setOnClickListener(v -> finish());

        if (btnAddToCart != null) {
            btnAddToCart.setOnClickListener(v -> {
                // Saat ditekan, sistem langsung mementalkan layar ke CartActivity (activity_cart.xml)
                Intent intent = new Intent(ProductDetailActivity.this, CartActivity.class);
                intent.putExtra("CART_PRODUK_KEY", jenisProduk);
                startActivity(intent);
            });
        }
    }
}