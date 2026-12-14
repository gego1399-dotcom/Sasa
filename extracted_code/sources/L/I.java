package L;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import java.util.List;

/* loaded from: classes3.dex */
public final class I implements io.flutter.plugin.platform.k {

    /* renamed from: a, reason: collision with root package name */
    public int f9419a;

    /* renamed from: b, reason: collision with root package name */
    public int f9420b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9421c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f9422d;

    /* renamed from: e, reason: collision with root package name */
    public Object f9423e;

    /* renamed from: f, reason: collision with root package name */
    public Object f9424f;

    public I(io.flutter.embedding.engine.renderer.g gVar) {
        this.f9419a = 0;
        this.f9420b = 0;
        this.f9421c = false;
        io.flutter.plugin.platform.z zVar = new io.flutter.plugin.platform.z(this);
        this.f9422d = gVar;
        this.f9423e = gVar.f47298b.surfaceTexture();
        gVar.f47300d = zVar;
    }

    @Override // io.flutter.plugin.platform.k
    public void a(int i10, int i11) {
        this.f9419a = i10;
        this.f9420b = i11;
        SurfaceTexture surfaceTexture = (SurfaceTexture) this.f9423e;
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i10, i11);
        }
    }

    @Override // io.flutter.plugin.platform.k
    public int getHeight() {
        return this.f9420b;
    }

    @Override // io.flutter.plugin.platform.k
    public long getId() {
        return ((io.flutter.embedding.engine.renderer.g) this.f9422d).f47297a;
    }

    @Override // io.flutter.plugin.platform.k
    public Surface getSurface() {
        Surface surface = (Surface) this.f9424f;
        if (surface == null || this.f9421c) {
            if (surface != null) {
                surface.release();
                this.f9424f = null;
            }
            this.f9424f = new Surface((SurfaceTexture) this.f9423e);
            this.f9421c = false;
        }
        SurfaceTexture surfaceTexture = (SurfaceTexture) this.f9423e;
        if (surfaceTexture == null || surfaceTexture.isReleased()) {
            return null;
        }
        return (Surface) this.f9424f;
    }

    @Override // io.flutter.plugin.platform.k
    public int getWidth() {
        return this.f9419a;
    }

    @Override // io.flutter.plugin.platform.k
    public void release() {
        this.f9423e = null;
        Surface surface = (Surface) this.f9424f;
        if (surface != null) {
            surface.release();
            this.f9424f = null;
        }
    }

    public I(J j10, List list) {
        this.f9424f = j10;
        this.f9422d = list;
        this.f9423e = new List[list.size()];
        if (list.isEmpty()) {
            H.b.a("NestedPrefetchController shouldn't be created with no states");
        }
    }
}
