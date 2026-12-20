package com.example.myapplication;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Component 1: Offline Support & Content Sync Manager.
 * Manages internal data storage (SharedPreferences + SQLite) and handles data synchronization.
 */
public class OfflineSyncManager {

    private static final String PREF_SYNC_NAME = "OfflineSyncPrefs";
    private static final String KEY_LAST_SYNC_TIME = "last_sync_timestamp";
    private static final String KEY_AUTO_SYNC_ENABLED = "auto_sync_enabled";
    private static final String KEY_SYNC_COUNT = "total_synced_items";

    private final SharedPreferences preferences;
    private final Context context;
    private final DatabaseHelper dbHelper;

    public OfflineSyncManager(Context context) {
        this.context = context.getApplicationContext();
        this.preferences = this.context.getSharedPreferences(PREF_SYNC_NAME, Context.MODE_PRIVATE);
        this.dbHelper = new DatabaseHelper(this.context);
    }

    /**
     * Checks if the device is connected to the Internet.
     */
    public boolean isNetworkAvailable() {
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        if (cm == null) return false;
        NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
        return activeNetwork != null && activeNetwork.isConnectedOrConnecting();
    }

    /**
     * Saves the last sync timestamp in SharedPreferences.
     */
    public void recordSyncSuccess(int itemCount) {
        String currentTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
        SharedPreferences.Editor editor = preferences.edit();
        editor.putString(KEY_LAST_SYNC_TIME, currentTime);
        editor.putInt(KEY_SYNC_COUNT, itemCount);
        editor.apply();
    }

    /**
     * Gets formatted last sync time string.
     */
    public String getLastSyncTime() {
        return preferences.getString(KEY_LAST_SYNC_TIME, "Never Synced");
    }

    /**
     * Gets total synced items count.
     */
    public int getSyncedItemsCount() {
        return preferences.getInt(KEY_SYNC_COUNT, 0);
    }

    /**
     * Enable or disable Auto Sync in SharedPreferences.
     */
    public void setAutoSyncEnabled(boolean enabled) {
        preferences.edit().putBoolean(KEY_AUTO_SYNC_ENABLED, enabled).apply();
    }

    public boolean isAutoSyncEnabled() {
        return preferences.getBoolean(KEY_AUTO_SYNC_ENABLED, true);
    }

    public DatabaseHelper getDbHelper() {
        return dbHelper;
    }
}
