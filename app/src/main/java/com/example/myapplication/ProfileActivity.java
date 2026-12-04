package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfileActivity extends AppCompatActivity {

    private TextView profileName;
    private TextView profileEmail;
    private String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);

        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        profileName = findViewById(R.id.profile_name);
        profileEmail = findViewById(R.id.profile_email);

        Intent intent = getIntent();
        if (intent != null && intent.hasExtra(MainActivity.EXTRA_USERNAME)) {
            username = intent.getStringExtra(MainActivity.EXTRA_USERNAME);
        }

        if (username == null || username.trim().isEmpty()) {
            username = AuthManager.DEFAULT_USERNAME;
        }

        if (profileName != null) {
            profileName.setText(username);
        }

        if (profileEmail != null) {
            profileEmail.setText("Email: " + username.toLowerCase() + "@example.com");
        }
    }

    public void onSkillClick(View view) {
        String skill = "";
        int id = view.getId();

        if (id == R.id.skill_android) {
            skill = "Android";
        } else if (id == R.id.skill_java) {
            skill = "Java";
        } else if (id == R.id.skill_kotlin) {
            skill = "Kotlin";
        } else if (id == R.id.skill_flutter) {
            skill = "Flutter";
        } else if (id == R.id.skill_react) {
            skill = "React Native";
        }

        Toast.makeText(this, "Skill Selected: " + skill, Toast.LENGTH_SHORT).show();
    }

    public void goToDashboard(View v) {
        Intent intent = new Intent(this, LandingActivity.class);
        intent.putExtra(MainActivity.EXTRA_USERNAME, username);
        startActivity(intent);
        finish();
    }

    public void goToLogin(View v) {
        logout(v);
    }

    public void logout(View v) {
        Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
