package com.example.nguyentruonghung_1150070013_bt1_bth1;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText txtX, txtY;
    private TextView txtResult;
    private Button btnPlus, btnMinus, btnMultiply, btnDivide, btnModulo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        initViews();
        bindEvents();
    }


    private void initViews() {
        txtX = findViewById(R.id.txtX);
        txtY = findViewById(R.id.txtY);
        txtResult = findViewById(R.id.txtResult);

        btnPlus = findViewById(R.id.btnPlus);
        btnMinus = findViewById(R.id.btnMinus);
        btnMultiply = findViewById(R.id.btnMultiply);
        btnDivide = findViewById(R.id.btnDivide);
        btnModulo = findViewById(R.id.btnModulo);
    }

    private void bindEvents() {
        btnPlus.setOnClickListener(v -> compute("+"));
        btnMinus.setOnClickListener(v -> compute("-"));
        btnMultiply.setOnClickListener(v -> compute("*"));
        btnDivide.setOnClickListener(v -> compute("/"));
        btnModulo.setOnClickListener(v -> compute("%"));
    }

    // 🔸 Hàm thực hiện phép tính theo nút được bấm
    private void compute(String op) {
        String sx = txtX.getText().toString().trim();
        String sy = txtY.getText().toString().trim();

        // Kiểm tra người dùng có nhập đủ dữ liệu chưa
        if (TextUtils.isEmpty(sx) || TextUtils.isEmpty(sy)) {
            txtResult.setText("Vui lòng nhập đủ 2 số!");
            return;
        }

        try {
            double x = Double.parseDouble(sx);
            double y = Double.parseDouble(sy);
            double result;

            switch (op) {
                case "+": result = x + y; break;
                case "-": result = x - y; break;
                case "*": result = x * y; break;
                case "/":
                    if (y == 0) {
                        txtResult.setText("Không thể chia cho 0");
                        return;
                    }
                    result = x / y;
                    break;
                case "%":
                    if (y == 0) {
                        txtResult.setText("Không thể chia cho 0");
                        return;
                    }
                    result = x % y;
                    break;
                default:
                    result = 0;
            }

            // Hiển thị kết quả (nếu là số nguyên thì bỏ .0)
            if (Math.abs(result - Math.round(result)) < 1e-9) {
                txtResult.setText(String.valueOf((long) Math.round(result)));
            } else {
                txtResult.setText(String.valueOf(result));
            }

        } catch (NumberFormatException e) {
            txtResult.setText("Lỗi nhập số!");
        }
    }
}
