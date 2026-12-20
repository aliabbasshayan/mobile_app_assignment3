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

public class LandingActivity extends AppCompatActivity {

    private TextView tvWelcome;
    private String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_landing);

        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        tvWelcome = findViewById(R.id.tvWelcome);

        Intent intent = getIntent();
        if (intent != null && intent.hasExtra(MainActivity.EXTRA_USERNAME)) {
            username = intent.getStringExtra(MainActivity.EXTRA_USERNAME);
        }

        if (username == null || username.trim().isEmpty()) {
            username = AuthManager.DEFAULT_USERNAME;
        }

        if (tvWelcome != null) {
            tvWelcome.setText("Welcome, " + username + "!");
        }
    }

    public void goToProfile(View v) {
        Intent intent = new Intent(this, ProfileActivity.class);
        intent.putExtra(MainActivity.EXTRA_USERNAME, username);
        startActivity(intent);
    }

    public void onModuleClick(View view) {
        int id = view.getId();

        if (id == R.id.cardCourses) {
            // Open Course Catalog with SQLite Data & RecyclerView Adapter
            Intent intent = new Intent(this, DrawerActivity.class);
            intent.putExtra(MainActivity.EXTRA_USERNAME, username);
            startActivity(intent);
        } else if (id == R.id.cardNotifications) {
            // Open Tab Navigation
            Intent intent = new Intent(this, TabNavigationActivity.class);
            intent.putExtra(MainActivity.EXTRA_USERNAME, username);
            startActivity(intent);
        } else if (id == R.id.cardSettings) {
            // Open Navigation Drawer
            Intent intent = new Intent(this, DrawerActivity.class);
            intent.putExtra(MainActivity.EXTRA_USERNAME, username);
            startActivity(intent);
        } else if (id == R.id.cardAnalytics) {
            // Open Web Services & REST API Sync Module
            Intent intent = new Intent(this, WebServiceActivity.class);
            startActivity(intent);
        } else if (id == R.id.cardHelp) {
            // Open Embedded Mini Browser (WebView)
            Intent intent = new Intent(this, WebViewActivity.class);
            startActivity(intent);
        }
    }

    public void logout(View v) {
        Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
