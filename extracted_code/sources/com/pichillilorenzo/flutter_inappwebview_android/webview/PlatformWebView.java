package com.pichillilorenzo.flutter_inappwebview_android.webview;

import android.view.View;
import io.flutter.plugin.platform.h;
import java.util.HashMap;

/* loaded from: classes4.dex */
public interface PlatformWebView extends h {
    @Override // io.flutter.plugin.platform.h
    /* synthetic */ void dispose();

    @Override // io.flutter.plugin.platform.h
    /* synthetic */ View getView();

    void makeInitialLoad(HashMap<String, Object> hashMap);

    @Override // io.flutter.plugin.platform.h
    /* bridge */ /* synthetic */ default void onFlutterViewAttached(View view) {
    }

    @Override // io.flutter.plugin.platform.h
    /* bridge */ /* synthetic */ default void onFlutterViewDetached() {
    }

    @Override // io.flutter.plugin.platform.h
    /* bridge */ /* synthetic */ default void onInputConnectionLocked() {
    }

    @Override // io.flutter.plugin.platform.h
    /* bridge */ /* synthetic */ default void onInputConnectionUnlocked() {
    }
}
