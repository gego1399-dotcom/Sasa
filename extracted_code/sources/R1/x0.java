package R1;

import android.view.WindowInsets;

/* loaded from: classes.dex */
public class x0 extends w0 {

    /* renamed from: s, reason: collision with root package name */
    public I1.b f13227s;

    public x0(H0 h02, WindowInsets windowInsets) {
        super(h02, windowInsets);
        this.f13227s = null;
    }

    @Override // R1.E0
    public H0 b() {
        return H0.g(null, this.f13217c.consumeStableInsets());
    }

    @Override // R1.E0
    public H0 c() {
        return H0.g(null, this.f13217c.consumeSystemWindowInsets());
    }

    @Override // R1.E0
    public final I1.b l() {
        if (this.f13227s == null) {
            WindowInsets windowInsets = this.f13217c;
            this.f13227s = I1.b.c(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f13227s;
    }

    @Override // R1.E0
    public boolean s() {
        return this.f13217c.isConsumed();
    }

    @Override // R1.E0
    public void z(I1.b bVar) {
        this.f13227s = bVar;
    }

    public x0(H0 h02, x0 x0Var) {
        super(h02, x0Var);
        this.f13227s = null;
        this.f13227s = x0Var.f13227s;
    }
}
