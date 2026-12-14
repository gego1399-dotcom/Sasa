package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import com.shakebugs.shake.internal.Y0;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$GLTextureConsumer;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.n;

/* loaded from: classes4.dex */
public final class m implements TextureRegistry$SurfaceProducer, TextureRegistry$GLTextureConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final long f47329a;

    /* renamed from: b, reason: collision with root package name */
    public int f47330b;

    /* renamed from: c, reason: collision with root package name */
    public int f47331c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f47332d;

    /* renamed from: e, reason: collision with root package name */
    public Surface f47333e;

    /* renamed from: f, reason: collision with root package name */
    public final g f47334f;

    /* renamed from: g, reason: collision with root package name */
    public final Handler f47335g;

    /* renamed from: h, reason: collision with root package name */
    public final FlutterJNI f47336h;

    public m(long j10, Handler handler, FlutterJNI flutterJNI, g gVar) {
        this.f47329a = j10;
        this.f47335g = handler;
        this.f47336h = flutterJNI;
        this.f47334f = gVar;
    }

    public final void finalize() {
        try {
            if (this.f47332d) {
                return;
            }
            release();
            this.f47335g.post(new Y0(this.f47329a, this.f47336h, 1));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final Surface getForcedNewSurface() {
        this.f47333e = null;
        return getSurface();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final int getHeight() {
        return this.f47331c;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final Surface getSurface() {
        Surface surface = this.f47333e;
        if (surface == null || !surface.isValid()) {
            this.f47333e = new Surface(this.f47334f.f47298b.surfaceTexture());
        }
        return this.f47333e;
    }

    @Override // io.flutter.view.TextureRegistry$GLTextureConsumer
    public final SurfaceTexture getSurfaceTexture() {
        return this.f47334f.f47298b.surfaceTexture();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final int getWidth() {
        return this.f47330b;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final boolean handlesCropAndRotation() {
        return true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer, io.flutter.view.o
    public final long id() {
        return this.f47329a;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer, io.flutter.view.o
    public final void release() {
        this.f47334f.release();
        this.f47333e.release();
        this.f47333e = null;
        this.f47332d = true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void scheduleFrame() {
        this.f47336h.markTextureFrameAvailable(this.f47329a);
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void setCallback(n nVar) {
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void setSize(int i10, int i11) {
        this.f47330b = i10;
        this.f47331c = i11;
        this.f47334f.f47298b.surfaceTexture().setDefaultBufferSize(i10, i11);
    }
}
