package com.example.nguyentruonghung_1150070013_lab2_th1.lab2ui;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;

import com.example.nguyentruonghung_1150070013_lab2_th1.MainActivity;
import com.example.nguyentruonghung_1150070013_lab2_th1.R;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class M000ActSplash extends AppCompatActivity {
    private final int[] COLORS = {
            Color.parseColor("#1abc9c"), Color.parseColor("#3498db"),
            Color.parseColor("#9b59b6"), Color.parseColor("#e67e22"),
            Color.parseColor("#e74c3c"), Color.parseColor("#2ecc71")
    };
    private final int[] ICONS = {
            R.drawable.img, R.drawable.img_1, R.drawable.bg_avatar
    };

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTheme(R.style.Full_Screen);
        setContentView(R.layout.m001_act_splash);

        FrameLayout root = findViewById(R.id.rootSplash);
        ImageView ivIcon = findViewById(R.id.ivIcon);

        Random rd = new Random();
        root.setBackgroundColor(COLORS[rd.nextInt(COLORS.length)]);
        ivIcon.setImageResource(ICONS[rd.nextInt(ICONS.length)]);

        // Chuyển sang Main sau 1.2s (để thấy random mỗi lần chạy)
        root.postDelayed(() -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        }, 1200);
    }
}
