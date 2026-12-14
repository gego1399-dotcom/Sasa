package I2;

import C2.C0223p;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import z2.C5372A;
import z2.C5373B;
import z2.InterfaceC5374C;

/* loaded from: classes.dex */
public final class C implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I f6940a;

    public C(I i10) {
        this.f6940a = i10;
    }

    public final void a(B2.d dVar) {
        I i10 = this.f6940a;
        i10.f6992i0 = dVar;
        i10.n.e(27, new Ch.d(9, dVar));
    }

    public final void b(hd.l0 l0Var) {
        this.f6940a.n.e(27, new Ch.d(12, l0Var));
    }

    public final void c(z2.D d7) {
        I i10 = this.f6940a;
        C0223p c0223p = i10.n;
        C5372A a2 = i10.f7010s0.a();
        int i11 = 0;
        while (true) {
            InterfaceC5374C[] interfaceC5374CArr = d7.f58760a;
            if (i11 >= interfaceC5374CArr.length) {
                break;
            }
            interfaceC5374CArr[i11].b(a2);
            i11++;
        }
        i10.f7010s0 = new C5373B(a2);
        C5373B C9 = i10.C();
        if (!C9.equals(i10.f6973U)) {
            i10.f6973U = C9;
            c0223p.c(14, new Ch.d(10, this));
        }
        c0223p.c(28, new Ch.d(11, d7));
        c0223p.b();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        Surface surface = new Surface(surfaceTexture);
        I i12 = this.f6940a;
        i12.c0(surface);
        i12.f6977Y = surface;
        i12.R(i10, i11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        I i10 = this.f6940a;
        i10.c0(null);
        i10.R(0, 0);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        this.f6940a.R(i10, i11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        this.f6940a.R(i11, i12);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        I i10 = this.f6940a;
        if (i10.b0) {
            i10.c0(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        I i10 = this.f6940a;
        if (i10.b0) {
            i10.c0(null);
        }
        i10.R(0, 0);
    }
}
