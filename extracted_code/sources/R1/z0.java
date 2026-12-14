package R1;

import android.view.WindowInsets;

/* loaded from: classes.dex */
public class z0 extends y0 {

    /* renamed from: t, reason: collision with root package name */
    public I1.b f13231t;
    public I1.b u;

    /* renamed from: v, reason: collision with root package name */
    public I1.b f13232v;

    public z0(H0 h02, WindowInsets windowInsets) {
        super(h02, windowInsets);
        this.f13231t = null;
        this.u = null;
        this.f13232v = null;
    }

    @Override // R1.E0
    public I1.b k() {
        if (this.u == null) {
            this.u = I1.b.d(this.f13217c.getMandatorySystemGestureInsets());
        }
        return this.u;
    }

    @Override // R1.E0
    public I1.b m() {
        if (this.f13231t == null) {
            this.f13231t = I1.b.d(this.f13217c.getSystemGestureInsets());
        }
        return this.f13231t;
    }

    @Override // R1.E0
    public I1.b o() {
        if (this.f13232v == null) {
            this.f13232v = I1.b.d(this.f13217c.getTappableElementInsets());
        }
        return this.f13232v;
    }

    @Override // R1.w0, R1.E0
    public H0 r(int i10, int i11, int i12, int i13) {
        return H0.g(null, this.f13217c.inset(i10, i11, i12, i13));
    }

    @Override // R1.x0, R1.E0
    public void z(I1.b bVar) {
    }

    public z0(H0 h02, z0 z0Var) {
        super(h02, z0Var);
        this.f13231t = null;
        this.u = null;
        this.f13232v = null;
    }
}
