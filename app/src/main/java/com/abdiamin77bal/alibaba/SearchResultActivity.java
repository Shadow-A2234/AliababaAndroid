package com.abdiamin77bal.alibaba;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class SearchResultActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_result);

        // 1. Inisialisasi ke-4 kontainer produk elektronik dari XML
        LinearLayout itemMesinCuci = findViewById(R.id.item_search_mesincuci);
        LinearLayout itemKulkas = findViewById(R.id.item_search_kulkas);
        LinearLayout itemAc = findViewById(R.id.item_search_ac);
        LinearLayout itemMesinCuciBesar = findViewById(R.id.item_search_mesincuci_besar);

        // 2. Aksi Klik -> Mengirimkan kunci data spesifik ke ProductDetailActivity
        if (itemMesinCuci != null) {
            itemMesinCuci.setOnClickListener(v -> bukaDetailProduk("mesincuci"));
        }
        if (itemKulkas != null) {
            itemKulkas.setOnClickListener(v -> bukaDetailProduk("kulkas"));
        }
        if (itemAc != null) {
            itemAc.setOnClickListener(v -> bukaDetailProduk("ac"));
        }
        if (itemMesinCuciBesar != null) {
            itemMesinCuciBesar.setOnClickListener(v -> bukaDetailProduk("mesincuci_besar"));
        }
    }

    // Fungsi taktis pelompat halaman dengan membawa kunci identitas produk
    private void bukaDetailProduk(String produkKey) {
        Intent intent = new Intent(SearchResultActivity.this, ProductDetailActivity.class);
        intent.putExtra("PRODUK_KEY", produkKey);
        startActivity(intent);
    }
}