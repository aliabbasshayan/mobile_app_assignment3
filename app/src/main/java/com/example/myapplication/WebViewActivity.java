package com.example.myapplication;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Component 3: Embedded Mini Browser / WebView Module.
 */
public class WebViewActivity extends AppCompatActivity {

    private EditText etUrl;
    private WebView webView;
    private ProgressBar progressBar;

    private static final String DEFAULT_URL = "https://google.com";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web_view);

        etUrl = findViewById(R.id.etUrl);
        webView = findViewById(R.id.webView);
        progressBar = findViewById(R.id.webViewProgressBar);

        setupWebView();
        loadUrl(DEFAULT_URL);
    }

    private void setupWebView() {
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);
        webSettings.setBuiltInZoomControls(true);
        webSettings.setDisplayZoomControls(false);

        // Keep navigation inside app WebView instead of launching Chrome
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                progressBar.setVisibility(View.VISIBLE);
                etUrl.setText(url);
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                progressBar.setVisibility(View.GONE);
            }

            @Override
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                super.onReceivedError(view, errorCode, description, failingUrl);
                progressBar.setVisibility(View.GONE);
                Toast.makeText(WebViewActivity.this, "Web Error: " + description, Toast.LENGTH_SHORT).show();
            }
        });

        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                if (newProgress < 100) {
                    progressBar.setVisibility(View.VISIBLE);
                } else {
                    progressBar.setVisibility(View.GONE);
                }
            }
        });
    }

    public void loadUrl(String url) {
        if (url == null || url.trim().isEmpty()) return;

        String formattedUrl = url.trim();
        if (!formattedUrl.startsWith("http://") && !formattedUrl.startsWith("https://")) {
            formattedUrl = "https://" + formattedUrl;
        }

        etUrl.setText(formattedUrl);
        webView.loadUrl(formattedUrl);
    }

    public void onGoClick(View view) {
        String inputUrl = etUrl.getText().toString();
        loadUrl(inputUrl);
    }

    public void onBackClick(View view) {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            Toast.makeText(this, "No previous page", Toast.LENGTH_SHORT).show();
        }
    }

    public void onForwardClick(View view) {
        if (webView.canGoForward()) {
            webView.goForward();
        } else {
            Toast.makeText(this, "No forward page", Toast.LENGTH_SHORT).show();
        }
    }

    public void onRefreshClick(View view) {
        webView.reload();
    }

    // Quick Bookmarks
    public void loadGoogle(View view) { loadUrl("https://google.com"); }
    public void loadWikipedia(View view) { loadUrl("https://wikipedia.org"); }
    public void loadGithub(View view) { loadUrl("https://github.com"); }
    public void loadAndroidDocs(View view) { loadUrl("https://developer.android.com"); }

    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
