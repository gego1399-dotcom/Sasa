package Hh;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;

/* loaded from: classes4.dex */
public final class q implements TextureView.SurfaceTextureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f6599a;

    public q(r rVar) {
        this.f6599a = rVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        r rVar = this.f6599a;
        rVar.f6600a = true;
        if (rVar.f6602c == null || rVar.f6601b) {
            return;
        }
        rVar.c();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        r rVar = this.f6599a;
        rVar.f6600a = false;
        io.flutter.embedding.engine.renderer.i iVar = rVar.f6602c;
        if (iVar != null && !rVar.f6601b) {
            if (iVar == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            iVar.h();
            Surface surface = rVar.f6603d;
            if (surface != null) {
                surface.release();
                rVar.f6603d = null;
            }
        }
        Surface surface2 = rVar.f6603d;
        if (surface2 == null) {
            return true;
        }
        surface2.release();
        rVar.f6603d = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        r rVar = this.f6599a;
        io.flutter.embedding.engine.renderer.i iVar = rVar.f6602c;
        if (iVar == null || rVar.f6601b) {
            return;
        }
        if (iVar == null) {
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
        iVar.f47321a.onSurfaceChanged(i10, i11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
