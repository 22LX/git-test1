package com.example.helloworld;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
public class MainActivity extends AppCompatActivity {

    private int count = 0;
    // 2026-12-14 吴俊俞 添加：自己的计数器
    private int countWjy = 0;
    // 2026-12-14 黎明辉 添加：自己的计数器
    private int countLmh = 0;
    // 2026-12-14 罗佳鑫 添加：自己的计数器
    private int countLjx = 0;
    // 2026-12-14 史佳曦 添加：自己的计数器
    private int countSjx = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnSun = findViewById(R.id.btnSun);
        TextView tvSun = findViewById(R.id.tvSun);

        btnSun.setOnClickListener(v -> {
            count++;
            tvSun.setText(String.valueOf(count));
        });

        // 2026-12-14 吴俊俞 添加：自己的计数器，点击后只加自己的数字
        Button btnWjy = findViewById(R.id.btnWjy);
        TextView tvWjy = findViewById(R.id.tvWjy);

        btnWjy.setOnClickListener(v -> {
            countWjy++;
            tvWjy.setText(String.valueOf(countWjy));
        });

        // 2026-12-14 黎明辉 添加：自己的计数器，点击后只加自己的数字
        Button btnLmh = findViewById(R.id.btnLmh);
        TextView tvLmh = findViewById(R.id.tvLmh);

        btnLmh.setOnClickListener(v -> {
            countLmh++;
            tvLmh.setText(String.valueOf(countLmh));
        });

        // 2026-12-14 罗佳鑫 添加：自己的计数器，点击后只加自己的数字
        Button btnLjx = findViewById(R.id.btnLjx);
        TextView tvLjx = findViewById(R.id.tvLjx);

        btnLjx.setOnClickListener(v -> {
            countLjx++;
            tvLjx.setText(String.valueOf(countLjx));
        });

        // 2026-12-14 史佳曦 添加：第五个计数器，点击后只加自己的数字
        Button btnSjx = findViewById(R.id.btnSjx);
        TextView tvSjx = findViewById(R.id.tvSjx);

        btnSjx.setOnClickListener(v -> {
            countSjx++;
            tvSjx.setText(String.valueOf(countSjx));
        });
    }
}
