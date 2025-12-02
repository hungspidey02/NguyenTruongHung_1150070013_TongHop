package com.example.nguyentruonghung_1150070013_bt2_th1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView imgDice;
    private Button btnRoll;
    private final Random rnd = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        imgDice = findViewById(R.id.imgDice);
        btnRoll = findViewById(R.id.btnRoll);
        btnRoll.setOnClickListener(v -> {
            int face = rnd.nextInt(6) + 1;
            int resId;
            switch (face) {
                case 1: resId = R.drawable.dice_1; break;
                case 2: resId = R.drawable.dice_2; break;
                case 3: resId = R.drawable.dice_3; break;
                case 4: resId = R.drawable.dice_4; break;
                case 5: resId = R.drawable.dice_5; break;
                default: resId = R.drawable.dice_6; break;
            }
            imgDice.setImageResource(resId);
        });
    }
}
