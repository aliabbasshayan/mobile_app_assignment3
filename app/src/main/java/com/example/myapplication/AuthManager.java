package com.example.myapplication;

import android.content.Context;
import android.content.SharedPreferences;

public class AuthManager {
    private static final String PREF_NAME = "UserAuthPrefs";
    private static final String KEY_USER_PREFIX = "user_pwd_";
    private static final String KEY_EMAIL_PREFIX = "user_email_";

    // Default hard-coded credentials
    public static final String DEFAULT_USERNAME = "admin";
    public static final String DEFAULT_PASSWORD = "password123";
    public static final String DEFAULT_EMAIL = "admin@example.com";

    private final SharedPreferences preferences;

    public AuthManager(Context context) {
        preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    /**
     * Authenticate user using hard-coded credentials or registered credentials in SharedPreferences.
     */
    public boolean authenticate(String username, String password) {
        if (username == null || password == null) {
            return false;
        }

        String trimmedUser = username.trim();

        // 1. Check hard-coded default user (unless password was updated)
        String savedPasswordForDefault = preferences.getString(KEY_USER_PREFIX + DEFAULT_USERNAME, null);
        if (trimmedUser.equalsIgnoreCase(DEFAULT_USERNAME)) {
            String expectedPassword = (savedPasswordForDefault != null) ? savedPasswordForDefault : DEFAULT_PASSWORD;
            return password.equals(expectedPassword);
        }

        // 2. Check registered users saved in SharedPreferences
        String savedPassword = preferences.getString(KEY_USER_PREFIX + trimmedUser.toLowerCase(), null);
        if (savedPassword != null) {
            return password.equals(savedPassword);
        }

        return false;
    }

    /**
     * Registers a new user and saves to SharedPreferences.
     */
    public boolean registerUser(String username, String email, String password) {
        if (username == null || email == null || password == null) {
            return false;
        }

        String keyUser = username.trim().toLowerCase();

        // Prevent overwriting default username unless intended
        SharedPreferences.Editor editor = preferences.edit();
        editor.putString(KEY_USER_PREFIX + keyUser, password);
        editor.putString(KEY_EMAIL_PREFIX + keyUser, email.trim());
        editor.apply();
        return true;
    }

    /**
     * Checks if username or email exists in hardcoded or registered credentials.
     */
    public boolean userExists(String identifier) {
        if (identifier == null || identifier.trim().isEmpty()) {
            return false;
        }
        String id = identifier.trim().toLowerCase();

        if (id.equalsIgnoreCase(DEFAULT_USERNAME) || id.equalsIgnoreCase(DEFAULT_EMAIL)) {
            return true;
        }

        if (preferences.contains(KEY_USER_PREFIX + id)) {
            return true;
        }

        // Check if any registered user has matching email
        for (String key : preferences.getAll().keySet()) {
            if (key.startsWith(KEY_EMAIL_PREFIX)) {
                String email = preferences.getString(key, "");
                if (id.equalsIgnoreCase(email)) {
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * Resolves identifier (username or email) to standard username.
     */
    public String resolveUsername(String identifier) {
        if (identifier == null) return DEFAULT_USERNAME;
        String id = identifier.trim().toLowerCase();

        if (id.equalsIgnoreCase(DEFAULT_USERNAME) || id.equalsIgnoreCase(DEFAULT_EMAIL)) {
            return DEFAULT_USERNAME;
        }

        if (preferences.contains(KEY_USER_PREFIX + id)) {
            return id;
        }

        for (String key : preferences.getAll().keySet()) {
            if (key.startsWith(KEY_EMAIL_PREFIX)) {
                String email = preferences.getString(key, "");
                if (id.equalsIgnoreCase(email)) {
                    // Extract username from key_email_username
                    return key.replace(KEY_EMAIL_PREFIX, "");
                }
            }
        }

        return id;
    }

    /**
     * Resets or updates the password for the resolved username.
     */
    public boolean resetPassword(String identifier, String newPassword) {
        String username = resolveUsername(identifier);
        if (username == null || newPassword == null || newPassword.trim().isEmpty()) {
            return false;
        }

        SharedPreferences.Editor editor = preferences.edit();
        editor.putString(KEY_USER_PREFIX + username.toLowerCase(), newPassword);
        editor.apply();
        return true;
    }
}
