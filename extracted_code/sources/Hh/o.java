package Hh;

import android.view.SurfaceHolder;

/* loaded from: classes.dex */
public final class o implements SurfaceHolder.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f6593a;

    public o(p pVar) {
        this.f6593a = pVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        p pVar = this.f6593a;
        io.flutter.embedding.engine.renderer.i iVar = pVar.f6596c;
        if (iVar == null || pVar.f6595b) {
            return;
        }
        if (iVar == null) {
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
        iVar.f47321a.onSurfaceChanged(i11, i12);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        p pVar = this.f6593a;
        pVar.f6594a = true;
        if (pVar.f6596c == null || pVar.f6595b) {
            return;
        }
        pVar.d();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        p pVar = this.f6593a;
        pVar.f6594a = false;
        io.flutter.embedding.engine.renderer.i iVar = pVar.f6596c;
        if (iVar == null || pVar.f6595b) {
            return;
        }
        if (iVar == null) {
            throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
        }
        iVar.h();
    }
}
