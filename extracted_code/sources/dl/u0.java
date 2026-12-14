package dl;

/* loaded from: classes.dex */
public final class u0 extends AbstractC3066s0 {

    /* renamed from: e, reason: collision with root package name */
    public final w0 f43029e;

    /* renamed from: f, reason: collision with root package name */
    public final v0 f43030f;

    /* renamed from: g, reason: collision with root package name */
    public final r f43031g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f43032h;

    public u0(w0 w0Var, v0 v0Var, r rVar, Object obj) {
        this.f43029e = w0Var;
        this.f43030f = v0Var;
        this.f43031g = rVar;
        this.f43032h = obj;
    }

    @Override // dl.AbstractC3066s0
    public final boolean j() {
        return false;
    }

    @Override // dl.AbstractC3066s0
    public final void k(Throwable th2) {
        r rVar = this.f43031g;
        r X10 = w0.X(rVar);
        w0 w0Var = this.f43029e;
        v0 v0Var = this.f43030f;
        Object obj = this.f43032h;
        if (X10 == null || !w0Var.g0(v0Var, X10, obj)) {
            v0Var.f43041a.c(new il.j(2), 2);
            r X11 = w0.X(rVar);
            if (X11 == null || !w0Var.g0(v0Var, X11, obj)) {
                w0Var.y(w0Var.I(v0Var, obj));
            }
        }
    }
}
