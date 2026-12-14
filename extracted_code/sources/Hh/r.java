package Hh;

import Rd.A0;
import android.content.Context;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import io.flutter.embedding.engine.FlutterJNI;

/* loaded from: classes4.dex */
public final class r extends TextureView implements io.flutter.embedding.engine.renderer.l {

    /* renamed from: a, reason: collision with root package name */
    public boolean f6600a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6601b;

    /* renamed from: c, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.i f6602c;

    /* renamed from: d, reason: collision with root package name */
    public Surface f6603d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f6604e;

    public r(Context context) {
        super(context, null);
        this.f6600a = false;
        this.f6601b = false;
        this.f6604e = false;
        setSurfaceTextureListener(new q(this));
        this.f6604e = A0.A(getContext());
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void a(io.flutter.embedding.engine.renderer.i iVar) {
        io.flutter.embedding.engine.renderer.i iVar2 = this.f6602c;
        if (iVar2 != null) {
            iVar2.h();
        }
        this.f6602c = iVar;
        resume();
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void b() {
        if (this.f6602c == null) {
            Log.w("FlutterTextureView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (getWindowToken() != null) {
            io.flutter.embedding.engine.renderer.i iVar = this.f6602c;
            if (iVar == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            iVar.h();
            Surface surface = this.f6603d;
            if (surface != null) {
                surface.release();
                this.f6603d = null;
            }
        }
        this.f6602c = null;
    }

    public final void c() {
        if (this.f6602c == null || getSurfaceTexture() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getSurfaceTexture() are non-null.");
        }
        Surface surface = this.f6603d;
        if (surface != null) {
            surface.release();
            this.f6603d = null;
        }
        Surface surface2 = new Surface(getSurfaceTexture());
        this.f6603d = surface2;
        io.flutter.embedding.engine.renderer.i iVar = this.f6602c;
        boolean z5 = this.f6601b;
        FlutterJNI flutterJNI = iVar.f47321a;
        if (!z5) {
            iVar.h();
        }
        iVar.f47323c = surface2;
        if (z5) {
            flutterJNI.onSurfaceWindowChanged(surface2);
        } else {
            flutterJNI.onSurfaceCreated(surface2);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public io.flutter.embedding.engine.renderer.i getAttachedRenderer() {
        return this.f6602c;
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        if (!this.f6604e) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        setMeasuredDimension(Math.max(View.MeasureSpec.getSize(i10), mode == 0 ? 1 : 0), Math.max(View.MeasureSpec.getSize(i11), View.MeasureSpec.getMode(i11) == 0 ? 1 : 0));
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void pause() {
        if (this.f6602c == null) {
            Log.w("FlutterTextureView", "pause() invoked when no FlutterRenderer was attached.");
        } else {
            this.f6601b = true;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void resume() {
        if (this.f6602c == null) {
            Log.w("FlutterTextureView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (this.f6600a) {
            c();
        }
        this.f6601b = false;
    }

    public void setRenderSurface(Surface surface) {
        this.f6603d = surface;
    }
}
