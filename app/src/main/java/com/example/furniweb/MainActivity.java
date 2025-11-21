package com.example.furniweb;  // Ensure package name is correct

import android.os.Bundle;
import android.util.Log;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.SslErrorHandler;
import android.net.http.SslError;
import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        WebView webView = findViewById(R.id.webView);

        // Prevents opening links in an external browser
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                view.loadUrl(request.getUrl().toString());
                return true;
            }

            @Override
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                Log.e("WebView SSL Error", "SSL Certificate Error: " + error.toString());
                // ⚠️ DO NOT use `handler.proceed();` in production, instead show a warning dialog
            }
        });



        // Enables WebView debugging (remove in production)
        webView.setWebChromeClient(new WebChromeClient());
        WebView.setWebContentsDebuggingEnabled(true);

        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true); // Enable JavaScript for React
        webSettings.setDomStorageEnabled(true); // Allow local storage
        webSettings.setCacheMode(WebSettings.LOAD_NO_CACHE); // Disable caching
        webView.clearCache(true);
        webView.clearHistory();

        // Security Enhancements
        webSettings.setAllowContentAccess(false);
        webSettings.setAllowFileAccess(false);
        webSettings.setBlockNetworkLoads(false);
        webSettings.setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW); // Allow mixed content

        // ✅ Force Mobile View (Main Changes)
        webSettings.setUseWideViewPort(true);  // Enables viewport scaling
        webSettings.setLoadWithOverviewMode(true); // Loads content in full screen
        webSettings.setSupportZoom(true);  // Allows pinch-to-zoom
        webSettings.setBuiltInZoomControls(true); // Enables zoom controls
        webSettings.setDisplayZoomControls(false); // Hides zoom controls for cleaner UI

        // ✅ Set User-Agent for Mobile View
        webSettings.setUserAgentString("Mozilla/5.0 (Linux; Android 10) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/89.0.4389.90 Mobile Safari/537.36");

        // Load your local server (Ensure backend is running)
        String url = "http://192.168.150.198:5173/";
        Log.d("WebView", "Loading URL: " + url);
        webView.loadUrl(url);
    }
}
