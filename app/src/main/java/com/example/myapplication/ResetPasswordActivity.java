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

public class ResetPasswordActivity extends AppCompatActivity {

    private AuthManager authManager;
    private String targetIdentifier;

    private TextView tvTargetAccount;
    private EditText etNewPassword;
    private EditText etConfirmNewPassword;
    private TextView tvMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reset_password);

        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        authManager = new AuthManager(this);

        tvTargetAccount = findViewById(R.id.tvTargetAccount);
        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmNewPassword = findViewById(R.id.etConfirmNewPassword);
        tvMessage = findViewById(R.id.tvResetMessage);

        Intent intent = getIntent();
        if (intent != null && intent.hasExtra(ForgotPasswordActivity.EXTRA_IDENTIFIER)) {
            targetIdentifier = intent.getStringExtra(ForgotPasswordActivity.EXTRA_IDENTIFIER);
        }

        if (targetIdentifier == null || targetIdentifier.trim().isEmpty()) {
            targetIdentifier = AuthManager.DEFAULT_USERNAME;
        }

        if (tvTargetAccount != null) {
            tvTargetAccount.setText("Updating password for: " + targetIdentifier);
        }
    }

    public void updatePassword(View v) {
        String newPassword = (etNewPassword != null) ? etNewPassword.getText().toString() : "";
        String confirmPassword = (etConfirmNewPassword != null) ? etConfirmNewPassword.getText().toString() : "";

        if (newPassword.isEmpty()) {
            showMessage("Please enter a new password.");
            return;
        }

        if (newPassword.length() < 4) {
            showMessage("Password must be at least 4 characters long.");
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            showMessage("Passwords do not match.");
            return;
        }

        boolean success = authManager.resetPassword(targetIdentifier, newPassword);

        if (success) {
            Toast.makeText(this, "Password updated successfully!", Toast.LENGTH_LONG).show();

            // Redirect to Login Page with prefilled username
            Intent loginIntent = new Intent(this, MainActivity.class);
            loginIntent.putExtra(MainActivity.EXTRA_USERNAME, authManager.resolveUsername(targetIdentifier));
            startActivity(loginIntent);
            finish();
        } else {
            showMessage("Failed to reset password. Please try again.");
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
