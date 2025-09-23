package com.example.ganpatidarshan;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.appcompat.app.AppCompatActivity;

public class MapActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);

        WebView webView = findViewById(R.id.webview_map);

        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);

        // Keep navigation inside WebView
        webView.setWebViewClient(new WebViewClient());

        // Load your Google My Maps embed link
        String mapUrl = "https://www.google.com/maps/d/embed?mid=1Teu7AW3efyHOpOG1zVz6d8Zz9VtZSWc&ehbc=2E312F";
        webView.loadUrl(mapUrl);
    }
}
