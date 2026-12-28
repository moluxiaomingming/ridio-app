package com.radio.simulator;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.webkit.JavascriptInterface;

public class JsBridge {
    private final Context context;

    public JsBridge(Context context) {
        this.context = context;
    }

    @JavascriptInterface
    public void play(String url, String name) {
        Log.d("JsBridge", "play: " + name + " " + url);
        Intent intent = new Intent(context, RadioService.class);
        intent.setAction("ACTION_PLAY");
        intent.putExtra("url", url);
        intent.putExtra("name", name);
        context.startService(intent);
    }

    @JavascriptInterface
    public void stop() {
        Intent intent = new Intent(context, RadioService.class);
        intent.setAction("ACTION_STOP");
        context.startService(intent);
    }
}
