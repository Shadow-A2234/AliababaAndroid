package com.abdiamin77bal.alibaba;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_landing);

        // 🌟 Kunci Warna Oranye Slogan tanpa merusak Constraint XML
        TextView tvSlogan = findViewById(R.id.tv_slogan);
        tvSlogan.setText(Html.fromHtml("Belanja Pintar, <font color='#FF6600'>Pengiriman<br/>Kilat</font>"));

        Button btnMulai = findViewById(R.id.btn_mulai);
        TextView tvSudahPunyaAkun = findViewById(R.id.tv_sudah_punya_akun);

        // Taktik Praktis: Mau klik Mulai atau Masuk, semuanya mendarat ke Sign In Options!
        btnMulai.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SignInOptionsActivity.class);
            startActivity(intent);
        });

        tvSudahPunyaAkun.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SignInOptionsActivity.class);
            startActivity(intent);
        });
    }
}