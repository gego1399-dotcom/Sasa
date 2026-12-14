package io.flutter.embedding.engine;

import android.view.Surface;

/* loaded from: classes.dex */
public class FlutterOverlaySurface {

    /* renamed from: id, reason: collision with root package name */
    private final int f47275id;
    private final Surface surface;

    public FlutterOverlaySurface(int i10, Surface surface) {
        this.f47275id = i10;
        this.surface = surface;
    }

    public int getId() {
        return this.f47275id;
    }

    public Surface getSurface() {
        return this.surface;
    }
}
