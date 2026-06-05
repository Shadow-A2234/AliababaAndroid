package com.abdiamin77bal.alibaba;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

// Jika file SignInOptionsActivity berada di sub-folder berbeda, hapus tanda komen di bawah ini:
// import com.abdiamin77bal.alibaba.SignInOptionsActivity;

public class LandingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_landing);

        // Kunci Warna Oranye Slogan tanpa merusak Constraint XML
        TextView tvSlogan = findViewById(R.id.tv_slogan);
        if (tvSlogan != null) {
            tvSlogan.setText(Html.fromHtml("Belanja Pintar, <font color='#FF6600'>Pengiriman<br/>Kilat</font>", Html.FROM_HTML_MODE_LEGACY));
        }

        Button btnMulai = findViewById(R.id.btn_mulai);
        TextView tvSudahPunyaAkun = findViewById(R.id.tv_sudah_punya_akun);

        // Taktik Praktis: Mau klik Mulai atau Masuk, semuanya mendarat ke Sign In Options!
        if (btnMulai != null) {
            btnMulai.setOnClickListener(v -> {
                Intent intent = new Intent(LandingActivity.this, SignInOptionsActivity.class);
                startActivity(intent);
            });
        }

        if (tvSudahPunyaAkun != null) {
            tvSudahPunyaAkun.setOnClickListener(v -> {
                Intent intent = new Intent(LandingActivity.this, SignInOptionsActivity.class);
                startActivity(intent);
            });
        }
    }
}