package com.petscreensaver.live;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/** Shows assets/index.html, which holds the whole pet scene. Used by the app and by the screensaver. */
@SuppressLint({"SetJavaScriptEnabled", "ViewConstructor"})
public class PetWebView extends WebView {

    public interface Host {
        boolean isDream();
        void close();
        void openScreensaverSettings();
    }

    private final Handler main = new Handler(Looper.getMainLooper());
    private final Host host;

    public PetWebView(Context context, Host host) {
        super(context);
        this.host = host;
        setBackgroundColor(Color.BLACK);
        setOverScrollMode(OVER_SCROLL_NEVER);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setHapticFeedbackEnabled(false);
        setLongClickable(true);
        setOnLongClickListener(v -> true);

        WebSettings s = getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        s.setTextZoom(100);

        setWebViewClient(new WebViewClient() {
            @Override
            public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
                main.post(PetWebView.this.host::close);
                return true;
            }
        });
        addJavascriptInterface(new Bridge(), "PetApp");
        loadUrl("file:///android_asset/index.html");
    }

    /** What the page can ask the app to do. Calls arrive on a background thread. */
    private class Bridge {
        @JavascriptInterface
        public boolean isDream() {
            return host.isDream();
        }

        @JavascriptInterface
        public void close() {
            main.post(host::close);
        }

        @JavascriptInterface
        public void openScreensaverSettings() {
            main.post(host::openScreensaverSettings);
        }
    }
}
