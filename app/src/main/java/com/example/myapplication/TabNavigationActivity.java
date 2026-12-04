package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class TabNavigationActivity extends AppCompatActivity {

    private TabLayout tabLayout;
    private ViewPager2 viewPager;
    private String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tab_navigation);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Tab Navigation");
        }

        Intent intent = getIntent();
        if (intent != null && intent.hasExtra(MainActivity.EXTRA_USERNAME)) {
            username = intent.getStringExtra(MainActivity.EXTRA_USERNAME);
        }
        if (username == null) username = AuthManager.DEFAULT_USERNAME;

        tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewPager);

        TabPagerAdapter adapter = new TabPagerAdapter(this);
        viewPager.setAdapter(adapter);

        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            switch (position) {
                case 0:
                    tab.setText("Courses");
                    tab.setIcon(android.R.drawable.ic_menu_agenda);
                    break;
                case 1:
                    tab.setText("News");
                    tab.setIcon(android.R.drawable.ic_menu_send);
                    break;
                case 2:
                    tab.setText("Settings");
                    tab.setIcon(android.R.drawable.ic_menu_preferences);
                    break;
            }
        }).attach();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_options, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();

        if (itemId == android.R.id.home) {
            finish();
            return true;
        } else if (itemId == R.id.action_add_course) {
            Toast.makeText(this, "Options Menu: Add Course", Toast.LENGTH_SHORT).show();
            return true;
        } else if (itemId == R.id.action_refresh) {
            Toast.makeText(this, "Options Menu: Refreshed", Toast.LENGTH_SHORT).show();
            return true;
        } else if (itemId == R.id.action_open_drawer) {
            Intent intent = new Intent(this, DrawerActivity.class);
            intent.putExtra(MainActivity.EXTRA_USERNAME, username);
            startActivity(intent);
            return true;
        } else if (itemId == R.id.action_about) {
            showAboutDialog();
            return true;
        } else if (itemId == R.id.action_logout) {
            logout();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void showAboutDialog() {
        new AlertDialog.Builder(this)
                .setTitle("About App (Assignment 3)")
                .setMessage("Android Application Development (Java + XML)\n\n" +
                        "Features:\n" +
                        "• SQLite Data Integration\n" +
                        "• RecyclerView & ListView Adapters\n" +
                        "• Options, Context, and Popup Menus\n" +
                        "• Tab & Navigation Drawer Components")
                .setPositiveButton("OK", null)
                .show();
    }

    private void logout() {
        Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
