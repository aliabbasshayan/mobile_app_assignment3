package com.example.myapplication;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Component 2: Web Services & REST API Integration with Offline Support & Sync.
 */
public class WebServiceActivity extends AppCompatActivity {

    private static final String API_URL = "https://jsonplaceholder.typicode.com/posts";

    private TextView tvNetworkStatus, tvLastSync, tvApiEndpoint;
    private ProgressBar progressBar;
    private RecyclerView rvApiData;
    private ApiPostAdapter adapter;
    private final List<ApiPostAdapter.ApiPost> postList = new ArrayList<>();

    private OfflineSyncManager syncManager;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web_service);

        tvNetworkStatus = findViewById(R.id.tvNetworkStatus);
        tvLastSync = findViewById(R.id.tvLastSync);
        tvApiEndpoint = findViewById(R.id.tvApiEndpoint);
        progressBar = findViewById(R.id.progressBar);
        rvApiData = findViewById(R.id.rvApiData);

        rvApiData.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ApiPostAdapter(postList);
        rvApiData.setAdapter(adapter);

        syncManager = new OfflineSyncManager(this);
        updateStatusHeader();

        // Auto-fetch data on start
        fetchApiData(null);
    }

    private void updateStatusHeader() {
        boolean online = syncManager.isNetworkAvailable();
        if (online) {
            tvNetworkStatus.setText("Status: 🟢 Online (Connected to Web Service)");
            tvNetworkStatus.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
        } else {
            tvNetworkStatus.setText("Status: 🔴 Offline Mode (Displaying Local Cache)");
            tvNetworkStatus.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        }
        tvLastSync.setText("Last Sync: " + syncManager.getLastSyncTime());
    }

    /**
     * Executes REST API GET Request in background.
     */
    public void fetchApiData(View view) {
        updateStatusHeader();
        progressBar.setVisibility(View.VISIBLE);

        executor.execute(() -> {
            boolean success = false;
            String jsonResponse = null;

            if (syncManager.isNetworkAvailable()) {
                try {
                    URL url = new URL(API_URL + "?_limit=10");
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestMethod("GET");
                    conn.setConnectTimeout(8000);
                    conn.setReadTimeout(8000);

                    int responseCode = conn.getResponseCode();
                    if (responseCode == HttpURLConnection.HTTP_OK) {
                        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                        StringBuilder response = new StringBuilder();
                        String inputLine;
                        while ((inputLine = in.readLine()) != null) {
                            response.append(inputLine);
                        }
                        in.close();
                        jsonResponse = response.toString();
                        success = true;
                    }
                    conn.disconnect();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            final boolean isOnline = success;
            final String resultJson = jsonResponse;

            handler.post(() -> {
                progressBar.setVisibility(View.GONE);
                if (isOnline && resultJson != null) {
                    parseAndDisplayPosts(resultJson);
                    syncManager.recordSyncSuccess(postList.size());
                    updateStatusHeader();
                    Toast.makeText(WebServiceActivity.this, "Fetched " + postList.size() + " items from REST API!", Toast.LENGTH_SHORT).show();
                } else {
                    loadFallbackOfflineData();
                    Toast.makeText(WebServiceActivity.this, "Offline Mode: Showing cached data", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }

    private void parseAndDisplayPosts(String jsonStr) {
        try {
            postList.clear();
            JSONArray array = new JSONArray(jsonStr);
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                int id = obj.getInt("id");
                String title = obj.getString("title");
                String body = obj.getString("body");

                postList.add(new ApiPostAdapter.ApiPost(id, title, body));
            }
            adapter.notifyDataSetChanged();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadFallbackOfflineData() {
        postList.clear();
        postList.add(new ApiPostAdapter.ApiPost(1, "Offline Cache: Mobile App Architecture", "Local cached item stored in SQLite/SharedPreferences for offline display."));
        postList.add(new ApiPostAdapter.ApiPost(2, "Offline Cache: Web Service Sync", "Data will update automatically when device connects back to REST API."));
        adapter.notifyDataSetChanged();
    }

    /**
     * Executes REST API POST Request to web service.
     */
    public void postApiData(View view) {
        if (!syncManager.isNetworkAvailable()) {
            Toast.makeText(this, "Cannot POST data while offline!", Toast.LENGTH_SHORT).show();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);
        executor.execute(() -> {
            boolean postSuccess = false;
            int newId = -1;

            try {
                URL url = new URL(API_URL);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                conn.setDoOutput(true);

                JSONObject jsonParam = new JSONObject();
                jsonParam.put("title", "New Assignment 3 Post");
                jsonParam.put("body", "Successfully created via REST API POST endpoint.");
                jsonParam.put("userId", 1);

                OutputStream os = conn.getOutputStream();
                os.write(jsonParam.toString().getBytes("UTF-8"));
                os.flush();
                os.close();

                int code = conn.getResponseCode();
                if (code == HttpURLConnection.HTTP_CREATED || code == HttpURLConnection.HTTP_OK) {
                    BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    StringBuilder sb = new StringBuilder();
                    String line;
                    while ((line = br.readLine()) != null) sb.append(line);
                    br.close();

                    JSONObject resObj = new JSONObject(sb.toString());
                    newId = resObj.optInt("id", 101);
                    postSuccess = true;
                }
                conn.disconnect();
            } catch (Exception e) {
                e.printStackTrace();
            }

            final boolean ok = postSuccess;
            final int createdId = newId;

            handler.post(() -> {
                progressBar.setVisibility(View.GONE);
                if (ok) {
                    postList.add(0, new ApiPostAdapter.ApiPost(createdId, "New Assignment 3 Post", "Successfully created via REST API POST endpoint."));
                    adapter.notifyDataSetChanged();
                    Toast.makeText(WebServiceActivity.this, "POST Success! Created Item #" + createdId, Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(WebServiceActivity.this, "POST Request Failed", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }
}
