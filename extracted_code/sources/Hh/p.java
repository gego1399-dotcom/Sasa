package Hh;

import Rd.A0;
import android.content.Context;
import android.graphics.Region;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceView;
import io.flutter.embedding.engine.FlutterJNI;

/* loaded from: classes.dex */
public final class p extends SurfaceView implements io.flutter.embedding.engine.renderer.l {

    /* renamed from: a, reason: collision with root package name */
    public boolean f6594a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6595b;

    /* renamed from: c, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.i f6596c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f6597d;

    /* renamed from: e, reason: collision with root package name */
    public final M f6598e;

    public p(Context context, boolean z5) {
        super(context, null);
        this.f6594a = false;
        this.f6595b = false;
        this.f6597d = false;
        M m = new M(new o(this), this, this.f6596c);
        this.f6598e = m;
        if (z5) {
            getHolder().setFormat(-2);
            setZOrderOnTop(true);
        }
        this.f6597d = A0.A(getContext());
        getHolder().addCallback(m);
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void a(io.flutter.embedding.engine.renderer.i iVar) {
        io.flutter.embedding.engine.renderer.i iVar2 = this.f6596c;
        if (iVar2 != null) {
            iVar2.h();
        }
        this.f6596c = iVar;
        ((M) this.f6598e.f6544d.f2418a).f6542b = iVar;
        resume();
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void b() {
        if (this.f6596c == null) {
            Log.w("FlutterSurfaceView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (getWindowToken() != null) {
            io.flutter.embedding.engine.renderer.i iVar = this.f6596c;
            if (iVar == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            iVar.h();
        }
        ((M) this.f6598e.f6544d.f2418a).f6542b = null;
        this.f6596c = null;
    }

    public final void d() {
        if (this.f6596c == null || getHolder() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getHolder() are non-null.");
        }
        io.flutter.embedding.engine.renderer.i iVar = this.f6596c;
        Surface surface = getHolder().getSurface();
        boolean z5 = this.f6595b;
        FlutterJNI flutterJNI = iVar.f47321a;
        if (!z5) {
            iVar.h();
        }
        iVar.f47323c = surface;
        if (z5) {
            flutterJNI.onSurfaceWindowChanged(surface);
        } else {
            flutterJNI.onSurfaceCreated(surface);
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (getAlpha() < 1.0f) {
            return false;
        }
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        int i10 = iArr[0];
        region.op(i10, iArr[1], (getRight() + i10) - getLeft(), (getBottom() + iArr[1]) - getTop(), Region.Op.DIFFERENCE);
        return true;
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public io.flutter.embedding.engine.renderer.i getAttachedRenderer() {
        return this.f6596c;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (this.f6597d) {
            im.c.H(i10, i11, new B5.K(2, this));
        } else {
            super.onMeasure(i10, i11);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void pause() {
        if (this.f6596c == null) {
            Log.w("FlutterSurfaceView", "pause() invoked when no FlutterRenderer was attached.");
        } else {
            this.f6595b = true;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void resume() {
        if (this.f6596c == null) {
            Log.w("FlutterSurfaceView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        C3.c cVar = this.f6598e.f6544d;
        if (this.f6594a) {
            d();
        }
        this.f6595b = false;
    }
}
