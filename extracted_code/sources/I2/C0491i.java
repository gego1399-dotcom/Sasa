package I2;

import android.content.Context;

/* renamed from: I2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0491i implements X {

    /* renamed from: a, reason: collision with root package name */
    public boolean f7244a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f7245b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f7246c;

    /* renamed from: d, reason: collision with root package name */
    public Object f7247d;

    /* renamed from: e, reason: collision with root package name */
    public Object f7248e;

    /* renamed from: f, reason: collision with root package name */
    public Object f7249f;

    public C0491i(Q q5, C2.I i10) {
        this.f7247d = q5;
        this.f7246c = new w0(i10);
        this.f7244a = true;
    }

    @Override // I2.X
    public boolean a() {
        if (this.f7244a) {
            ((w0) this.f7246c).getClass();
            return false;
        }
        X x10 = (X) this.f7249f;
        x10.getClass();
        return x10.a();
    }

    public void b(AbstractC0483a abstractC0483a) {
        X x10;
        X j10 = abstractC0483a.j();
        if (j10 == null || j10 == (x10 = (X) this.f7249f)) {
            return;
        }
        if (x10 != null) {
            throw C0493k.d(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.f7249f = j10;
        this.f7248e = abstractC0483a;
        ((K2.S) j10).e((z2.H) ((w0) this.f7246c).f7376e);
    }

    @Override // I2.X
    public z2.H c() {
        X x10 = (X) this.f7249f;
        return x10 != null ? x10.c() : (z2.H) ((w0) this.f7246c).f7376e;
    }

    @Override // I2.X
    public long d() {
        if (this.f7244a) {
            return ((w0) this.f7246c).d();
        }
        X x10 = (X) this.f7249f;
        x10.getClass();
        return x10.d();
    }

    @Override // I2.X
    public void e(z2.H h6) {
        X x10 = (X) this.f7249f;
        if (x10 != null) {
            x10.e(h6);
            h6 = ((X) this.f7249f).c();
        }
        ((w0) this.f7246c).e(h6);
    }

    public C0491i(Context context) {
        this.f7244a = true;
        this.f7245b = false;
        this.f7246c = context;
    }
}
