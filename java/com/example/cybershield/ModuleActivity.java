package com.example.cybershield;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ModuleActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_module);

        String title = getIntent().getStringExtra("MODULE_TITLE");
        TextView moduleTitle = findViewById(R.id.moduleTitle);
        TextView moduleContent = findViewById(R.id.moduleContent);

        moduleTitle.setText(title);

        switch(title) {
            case "Safe Browsing":
                moduleContent.setText("Avoid suspicious links, use HTTPS, keep browser updated.");
                break;
            case "Password Management":
                moduleContent.setText("Use strong unique passwords, enable 2FA, avoid reuse.");
                break;
            case "Phishing Detection":
                moduleContent.setText("Check sender email, beware urgent requests, don’t click unknown attachments.");
                break;
        }
    }
}
