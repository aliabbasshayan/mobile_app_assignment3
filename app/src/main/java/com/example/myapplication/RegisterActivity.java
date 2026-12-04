package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegisterActivity extends AppCompatActivity {

    private AuthManager authManager;
    private EditText etUsername;
    private EditText etEmail;
    private EditText etPassword;
    private EditText etConfirmPassword;
    private TextView tvMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        authManager = new AuthManager(this);

        etUsername = findViewById(R.id.etRegisterUsername);
        etEmail = findViewById(R.id.etRegisterEmail);
        etPassword = findViewById(R.id.etRegisterPassword);
        etConfirmPassword = findViewById(R.id.etRegisterConfirmPassword);
        tvMessage = findViewById(R.id.tvRegisterMessage);
    }

    public void registerUser(View v) {
        String username = (etUsername != null) ? etUsername.getText().toString().trim() : "";
        String email = (etEmail != null) ? etEmail.getText().toString().trim() : "";
        String password = (etPassword != null) ? etPassword.getText().toString() : "";
        String confirmPassword = (etConfirmPassword != null) ? etConfirmPassword.getText().toString() : "";

        if (username.isEmpty()) {
            showMessage("Please enter a username.");
            return;
        }

        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            showMessage("Please enter a valid email address.");
            return;
        }

        if (password.isEmpty()) {
            showMessage("Please enter a password.");
            return;
        }

        if (password.length() < 4) {
            showMessage("Password must be at least 4 characters.");
            return;
        }

        if (!password.equals(confirmPassword)) {
            showMessage("Passwords do not match.");
            return;
        }

        if (authManager.userExists(username)) {
            showMessage("Username is already taken.");
            return;
        }

        boolean success = authManager.registerUser(username, email, password);
        if (success) {
            Toast.makeText(this, "Registration Successful!", Toast.LENGTH_SHORT).show();

            // Navigate directly to Landing Screen after registration
            Intent landingIntent = new Intent(this, LandingActivity.class);
            landingIntent.putExtra(MainActivity.EXTRA_USERNAME, username);
            startActivity(landingIntent);
            finish();
        } else {
            showMessage("Failed to create account. Try again.");
        }
    }

    public void goToLogin(View v) {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();
    }

    private void showMessage(String message) {
        if (tvMessage != null) {
            tvMessage.setText(message);
        }
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
