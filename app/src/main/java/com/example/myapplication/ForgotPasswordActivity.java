package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ForgotPasswordActivity extends AppCompatActivity {

    public static final String EXTRA_IDENTIFIER = "extra_identifier";

    private AuthManager authManager;
    private EditText etIdentifier;
    private TextView tvMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_forgot_password);

        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        authManager = new AuthManager(this);

        etIdentifier = findViewById(R.id.etForgotIdentifier);
        tvMessage = findViewById(R.id.tvForgotMessage);
    }

    public void verifyUser(View v) {
        String identifier = (etIdentifier != null) ? etIdentifier.getText().toString().trim() : "";

        if (identifier.isEmpty()) {
            showMessage("Please enter your username or email address.");
            return;
        }

        boolean exists = authManager.userExists(identifier);

        if (exists) {
            Toast.makeText(this, "Account verified! Proceeding to reset password.", Toast.LENGTH_SHORT).show();

            Intent resetIntent = new Intent(this, ResetPasswordActivity.class);
            resetIntent.putExtra(EXTRA_IDENTIFIER, identifier);
            startActivity(resetIntent);
            finish();
        } else {
            showMessage("Account not found. Try 'admin' or create a new account.");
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
