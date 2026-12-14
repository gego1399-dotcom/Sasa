package Hh;

import android.view.SurfaceHolder;

/* loaded from: classes.dex */
public final class M implements SurfaceHolder.Callback2 {

    /* renamed from: a, reason: collision with root package name */
    public final p f6541a;

    /* renamed from: b, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.i f6542b;

    /* renamed from: c, reason: collision with root package name */
    public final o f6543c;

    /* renamed from: d, reason: collision with root package name */
    public final C3.c f6544d;

    public M(o oVar, p pVar, io.flutter.embedding.engine.renderer.i iVar) {
        new C0446b(2, this);
        this.f6544d = new C3.c(this);
        this.f6543c = oVar;
        this.f6542b = iVar;
        this.f6541a = pVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        this.f6543c.surfaceChanged(surfaceHolder, i10, i11, i12);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f6543c.surfaceCreated(surfaceHolder);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f6543c.surfaceDestroyed(surfaceHolder);
    }

    @Override // android.view.SurfaceHolder.Callback2
    public final void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }

    @Override // android.view.SurfaceHolder.Callback2
    public final void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        io.flutter.embedding.engine.renderer.i iVar = this.f6542b;
        if (iVar == null) {
            return;
        }
        L l10 = new L(this, runnable);
        iVar.f47321a.addIsDisplayingFlutterUiListener(l10);
        if (iVar.f47324d) {
            l10.b();
        }
    }
}
