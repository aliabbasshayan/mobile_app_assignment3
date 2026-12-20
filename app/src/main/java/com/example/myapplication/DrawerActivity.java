package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.google.android.material.navigation.NavigationView;

public class DrawerActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_drawer);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.drawer_layout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(this);

        Intent intent = getIntent();
        if (intent != null && intent.hasExtra(MainActivity.EXTRA_USERNAME)) {
            username = intent.getStringExtra(MainActivity.EXTRA_USERNAME);
        }
        if (username == null) username = AuthManager.DEFAULT_USERNAME;

        // Set Nav Header text
        View headerView = navigationView.getHeaderView(0);
        if (headerView != null) {
            TextView tvName = headerView.findViewById(R.id.tvNavHeaderName);
            TextView tvEmail = headerView.findViewById(R.id.tvNavHeaderEmail);
            if (tvName != null) tvName.setText("Welcome, " + username + "!");
            if (tvEmail != null) tvEmail.setText(username.toLowerCase() + "@example.com");
        }

        // Default to Course List fragment on start
        if (savedInstanceState == null) {
            loadFragment(new CourseListFragment());
            navigationView.setCheckedItem(R.id.nav_courses);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Course Catalog");
            }
        }
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.content_frame, fragment)
                .commit();
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.nav_home) {
            Intent intent = new Intent(this, LandingActivity.class);
            intent.putExtra(MainActivity.EXTRA_USERNAME, username);
            startActivity(intent);
        } else if (id == R.id.nav_courses) {
            loadFragment(new CourseListFragment());
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Course Catalog (SQLite Data)");
            }
        } else if (id == R.id.nav_tabs) {
            Intent intent = new Intent(this, TabNavigationActivity.class);
            intent.putExtra(MainActivity.EXTRA_USERNAME, username);
            startActivity(intent);
        } else if (id == R.id.nav_profile) {
            Intent intent = new Intent(this, ProfileActivity.class);
            intent.putExtra(MainActivity.EXTRA_USERNAME, username);
            startActivity(intent);
        } else if (id == R.id.nav_web_services) {
            Intent intent = new Intent(this, WebServiceActivity.class);
            startActivity(intent);
        } else if (id == R.id.nav_mini_browser) {
            Intent intent = new Intent(this, WebViewActivity.class);
            startActivity(intent);
        } else if (id == R.id.nav_logout) {
            logout();
        }

        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_options, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();

        if (itemId == R.id.action_add_course) {
            Fragment currentFragment = getSupportFragmentManager().findFragmentById(R.id.content_frame);
            if (currentFragment instanceof CourseListFragment) {
                ((CourseListFragment) currentFragment).showCourseDialog(null);
            } else {
                Toast.makeText(this, "Switching to Course List to add course", Toast.LENGTH_SHORT).show();
                CourseListFragment courseFragment = new CourseListFragment();
                loadFragment(courseFragment);
            }
            return true;
        } else if (itemId == R.id.action_refresh) {
            Fragment currentFragment = getSupportFragmentManager().findFragmentById(R.id.content_frame);
            if (currentFragment instanceof CourseListFragment) {
                ((CourseListFragment) currentFragment).loadCourses();
            }
            Toast.makeText(this, "Data refreshed from SQLite database!", Toast.LENGTH_SHORT).show();
            return true;
        } else if (itemId == R.id.action_open_tabs) {
            Intent intent = new Intent(this, TabNavigationActivity.class);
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
                .setTitle("About App — Assignment 3")
                .setMessage("Android Application Development (Java + XML)\n\n" +
                        "• SQLite Internal Database Integration\n" +
                        "• Custom RecyclerView & Default Adapters\n" +
                        "• Options, Context, and Popup Menus\n" +
                        "• Tab Navigation & Navigation Drawer")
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

    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}
