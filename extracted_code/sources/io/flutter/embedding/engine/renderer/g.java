package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import com.shakebugs.shake.internal.Y0;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$SurfaceTextureEntry;

/* loaded from: classes4.dex */
public final class g implements TextureRegistry$SurfaceTextureEntry, io.flutter.view.m {

    /* renamed from: a, reason: collision with root package name */
    public final long f47297a;

    /* renamed from: b, reason: collision with root package name */
    public final SurfaceTextureWrapper f47298b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f47299c;

    /* renamed from: d, reason: collision with root package name */
    public io.flutter.view.m f47300d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f47301e;

    public g(i iVar, long j10, SurfaceTexture surfaceTexture) {
        this.f47301e = iVar;
        this.f47297a = j10;
        SurfaceTextureWrapper surfaceTextureWrapper = new SurfaceTextureWrapper(surfaceTexture, new b(1, this));
        this.f47298b = surfaceTextureWrapper;
        surfaceTextureWrapper.surfaceTexture().setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: io.flutter.embedding.engine.renderer.f
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                g gVar = g.this;
                FlutterJNI flutterJNI = gVar.f47301e.f47321a;
                if (gVar.f47299c || !flutterJNI.isAttached()) {
                    return;
                }
                gVar.f47298b.markDirty();
                flutterJNI.scheduleFrame();
            }
        }, new Handler());
    }

    public final SurfaceTextureWrapper a() {
        return this.f47298b;
    }

    public final void finalize() {
        try {
            if (this.f47299c) {
                return;
            }
            i iVar = this.f47301e;
            iVar.f47325e.post(new Y0(this.f47297a, iVar.f47321a, 1));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry, io.flutter.view.o
    public final long id() {
        return this.f47297a;
    }

    @Override // io.flutter.view.m
    public final void onTrimMemory(int i10) {
        io.flutter.view.m mVar = this.f47300d;
        if (mVar != null) {
            mVar.onTrimMemory(i10);
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry, io.flutter.view.o
    public final void release() {
        if (this.f47299c) {
            return;
        }
        this.f47298b.release();
        long j10 = this.f47297a;
        i iVar = this.f47301e;
        iVar.f47321a.unregisterTexture(j10);
        iVar.f(this);
        this.f47299c = true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void setOnFrameConsumedListener(io.flutter.view.l lVar) {
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void setOnTrimMemoryListener(io.flutter.view.m mVar) {
        this.f47300d = mVar;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final SurfaceTexture surfaceTexture() {
        return this.f47298b.surfaceTexture();
    }
}
