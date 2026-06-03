package com.product.sfa.utils;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.webkit.WebView;

import com.product.sfa.R;

public class WebViewActivity extends AppCompatActivity {

    String url = "";
    WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web_view);

        getIntentValues();
        webView = findViewById(R.id.web_view);
        webView.loadUrl(url);
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("url")) {
            url = getIntent().getStringExtra("url");

        } else {
            throw new RuntimeException("No url has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        url = savedInstanceState.getString("url");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("url", url);
    }
}