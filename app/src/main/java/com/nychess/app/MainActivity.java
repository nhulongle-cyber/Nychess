package com.nychess.app;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Window;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/**
 * NyChess runs as a web page bundled inside the app (app/src/main/assets/index.html).
 * This activity shows it full-screen in a WebView.
 */
public class MainActivity extends Activity {
    private WebView web;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setStatusBarColor(Color.parseColor("#1D5A3B"));

        web = new WebView(this);
        web.setBackgroundColor(Color.parseColor("#EEF2EA"));
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);      // the game is written in JavaScript
        s.setDomStorageEnabled(true);      // saves your profile, orbs and past games on the phone
        s.setMediaPlaybackRequiresUserGesture(true);
        s.setSupportZoom(false);
        web.setWebViewClient(new WebViewClient());
        web.setWebChromeClient(new WebChromeClient());
        setContentView(web);

        if (savedInstanceState != null) {
            web.restoreState(savedInstanceState);
        } else {
            web.loadUrl("file:///android_asset/index.html");
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        web.saveState(outState);
    }

    /** The phone's Back button goes back to the NyChess menu; on the menu it closes the app. */
    @Override
    public void onBackPressed() {
        web.evaluateJavascript("(window.nyBack ? window.nyBack() : false)", value -> {
            if (!"true".equals(value)) {
                MainActivity.super.onBackPressed();
            }
        });
    }

    @Override
    protected void onPause() { super.onPause(); web.onPause(); }

    @Override
    protected void onResume() { super.onResume(); web.onResume(); }
}
