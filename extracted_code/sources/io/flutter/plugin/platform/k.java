package io.flutter.plugin.platform;

import android.view.Surface;

/* loaded from: classes4.dex */
public interface k {
    void a(int i10, int i11);

    int getHeight();

    long getId();

    Surface getSurface();

    int getWidth();

    void release();

    default void scheduleFrame() {
    }
}
