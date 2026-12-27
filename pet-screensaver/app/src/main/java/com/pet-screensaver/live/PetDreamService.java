package com.petscreensaver.live;

import android.service.dreams.DreamService;

/** The real Android screensaver. It is interactive, so the toys can be thrown while it runs. */
public class PetDreamService extends DreamService implements PetWebView.Host {

    private PetWebView web;

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setInteractive(true);
        setFullscreen(true);
        setScreenBright(true);
        web = new PetWebView(this, this);
        setContentView(web);
    }

    @Override
    public void onDreamingStarted() {
        super.onDreamingStarted();
        if (web != null) web.onResume();
    }

    @Override
    public void onDreamingStopped() {
        if (web != null) web.onPause();
        super.onDreamingStopped();
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (web != null) {
            web.destroy();
            web = null;
        }
    }

    @Override
    public boolean isDream() {
        return true;
    }

    @Override
    public void close() {
        finish();
    }

    @Override
    public void openScreensaverSettings() {
        // only offered in the app, not while the screensaver runs
    }
}
