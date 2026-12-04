package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_USERNAME = "extra_username";

    private AuthManager authManager;
    private EditText etName;
    private EditText etPassword;
    private TextView tvMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        authManager = new AuthManager(this);

        etName = findViewById(R.id.etName);
        etPassword = findViewById(R.id.etPassword);
        tvMessage = findViewById(R.id.tvMessage);

        Button btnReset = findViewById(R.id.btnReset);
        if (btnReset != null) {
            btnReset.setOnClickListener(v -> {
                if (etName != null) etName.setText("");
                if (etPassword != null) etPassword.setText("");
                if (tvMessage != null) tvMessage.setText("");
                Toast.makeText(MainActivity.this, "Fields cleared!", Toast.LENGTH_SHORT).show();
            });
        }

        // Handle prefilled username if redirected from Registration or Reset Password
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra(EXTRA_USERNAME)) {
            String prefilledUser = intent.getStringExtra(EXTRA_USERNAME);
            if (prefilledUser != null && etName != null) {
                etName.setText(prefilledUser);
            }
        }
    }

    public void login(View v) {
        String strName = (etName != null) ? etName.getText().toString().trim() : "";
        String strPassword = (etPassword != null) ? etPassword.getText().toString() : "";

        if (strName.isEmpty()) {
            Toast.makeText(this, "Please enter username", Toast.LENGTH_SHORT).show();
            if (tvMessage != null) tvMessage.setText("Please enter username");
            return;
        }

        if (strPassword.isEmpty()) {
            Toast.makeText(this, "Please enter password", Toast.LENGTH_SHORT).show();
            if (tvMessage != null) tvMessage.setText("Please enter password");
            return;
        }

        // Authenticate using hard-coded credentials or registered credentials
        boolean isAuthenticated = authManager.authenticate(strName, strPassword);

        if (isAuthenticated) {
            if (tvMessage != null) {
                tvMessage.setText("Welcome " + strName + "!");
            }
            Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show();

            // Navigate to Landing Screen (Home Page)
            Intent landingIntent = new Intent(this, LandingActivity.class);
            landingIntent.putExtra(EXTRA_USERNAME, authManager.resolveUsername(strName));
            startActivity(landingIntent);
            finish(); // Close login activity after successful login
        } else {
            if (tvMessage != null) {
                tvMessage.setText("Invalid username or password. Default: admin / password123");
            }
            Toast.makeText(this, "Authentication failed!", Toast.LENGTH_LONG).show();
        }
    }

    public void goToRegister(View v) {
        Intent intent = new Intent(this, RegisterActivity.class);
        startActivity(intent);
    }

    public void goToForgotPassword(View v) {
        Intent intent = new Intent(this, ForgotPasswordActivity.class);
        startActivity(intent);
    }

    public void goToProfile(View v) {
        Intent intent = new Intent(this, ProfileActivity.class);
        startActivity(intent);
    }
}
