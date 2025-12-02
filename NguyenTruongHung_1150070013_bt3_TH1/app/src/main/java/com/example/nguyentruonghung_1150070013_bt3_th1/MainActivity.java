package com.example.nguyentruonghung_1150070013_bt3_th1;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {
    private EditText edtPhone, edtMessage;
    private static final int REQ_CALL_PHONE = 1001;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edtPhone   = findViewById(R.id.edtPhone);
        edtMessage = findViewById(R.id.edtMessage);

        Button btnDial = findViewById(R.id.btnDial);
        Button btnCall = findViewById(R.id.btnCall);
        Button btnSms  = findViewById(R.id.btnSms);

        btnDial.setOnClickListener(v -> {
            String phone = edtPhone.getText().toString().trim();
            if (phone.isEmpty()) { toast("Nhập số điện thoại trước đã."); return; }
            startActivity(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + phone)));
        });

        btnCall.setOnClickListener(v -> {
            String phone = edtPhone.getText().toString().trim();
            if (phone.isEmpty()) { toast("Nhập số điện thoại trước đã."); return; }
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.CALL_PHONE}, REQ_CALL_PHONE);
            } else {
                callNow(phone);
            }
        });

        btnSms.setOnClickListener(v -> {
            String phone = edtPhone.getText().toString().trim();
            String body  = edtMessage.getText().toString().trim();
            if (phone.isEmpty()) { toast("Nhập số điện thoại trước đã."); return; }
            Intent i = new Intent(Intent.ACTION_SENDTO);
            i.setData(Uri.parse("smsto:" + Uri.encode(phone)));
            if (!body.isEmpty()) i.putExtra("sms_body", body);
            startActivity(i);
        });
    }

    private void callNow(String phone) {
        Intent i = new Intent(Intent.ACTION_CALL, Uri.parse("tel:" + phone));
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE)
                == PackageManager.PERMISSION_GRANTED) {
            startActivity(i);
        } else {
            toast("Chưa có quyền CALL_PHONE.");
        }
    }

    private void toast(String msg) { Toast.makeText(this, msg, Toast.LENGTH_SHORT).show(); }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQ_CALL_PHONE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                String phone = edtPhone.getText().toString().trim();
                if (!phone.isEmpty()) callNow(phone);
            } else {
                toast("Từ chối quyền gọi điện — dùng nút Dial thay thế.");
            }
        }
    }
}
