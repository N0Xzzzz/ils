package com.example.cybershield;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DashboardActivity extends AppCompatActivity {
    Button safeBrowsingBtn, passwordBtn, phishingBtn, quizBtn;
    TextView clockText;
    Handler handler = new Handler();
    Runnable runnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Buttons
        safeBrowsingBtn = findViewById(R.id.safeBrowsingBtn);
        passwordBtn = findViewById(R.id.passwordBtn);
        phishingBtn = findViewById(R.id.phishingBtn);
        quizBtn = findViewById(R.id.quizBtn);

        // Clock
        clockText = findViewById(R.id.clockText);
        runnable = new Runnable() {
            @Override
            public void run() {
                String currentTime = new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date());
                clockText.setText("🕒 " + currentTime);
                handler.postDelayed(this, 1000); // update every second
            }
        };
        handler.post(runnable);

        // Navigation
        safeBrowsingBtn.setOnClickListener(v -> openModule("Safe Browsing"));
        passwordBtn.setOnClickListener(v -> openModule("Password Management"));
        phishingBtn.setOnClickListener(v -> openModule("Phishing Detection"));
        quizBtn.setOnClickListener(v -> startActivity(new Intent(this, QuizActivity.class)));
    }

    private void openModule(String title) {
        Intent intent = new Intent(this, ModuleActivity.class);
        intent.putExtra("MODULE_TITLE", title);
        startActivity(intent);
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}
