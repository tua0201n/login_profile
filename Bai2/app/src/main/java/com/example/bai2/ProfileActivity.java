package com.example.bai2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    TextView tvProfileName;
    ImageView btnSettings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        tvProfileName = findViewById(R.id.tvProfileName);
        btnSettings = findViewById(R.id.btnSettings);

        // Hiển thị tên người dùng từ Login
        String username = getIntent().getStringExtra("username");
        if (username != null) {
            tvProfileName.setText(username + "'s Profile");
        }

        // Khi nhấn vào icon bánh răng → quay lại màn hình login
        btnSettings.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish(); // đóng trang hiện tại
        });
    }
}
