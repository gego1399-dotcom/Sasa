package d3;

import c3.d0;
import c3.e0;

/* renamed from: d3.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2856g implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final C2858i f41773a;

    /* renamed from: b, reason: collision with root package name */
    public final d0 f41774b;

    /* renamed from: c, reason: collision with root package name */
    public final int f41775c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f41776d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2858i f41777e;

    public C2856g(C2858i c2858i, C2858i c2858i2, d0 d0Var, int i10) {
        this.f41777e = c2858i;
        this.f41773a = c2858i2;
        this.f41774b = d0Var;
        this.f41775c = i10;
    }

    @Override // c3.e0
    public final void a() {
    }

    public final void b() {
        if (this.f41776d) {
            return;
        }
        C2858i c2858i = this.f41777e;
        O2.e eVar = c2858i.f41784g;
        int[] iArr = c2858i.f41779b;
        int i10 = this.f41775c;
        eVar.b(iArr[i10], c2858i.f41780c[i10], 0, null, c2858i.f41795t);
        this.f41776d = true;
    }

    @Override // c3.e0
    public final boolean isReady() {
        C2858i c2858i = this.f41777e;
        return !c2858i.y() && this.f41774b.x(c2858i.f41799y);
    }

    @Override // c3.e0
    public final int m(long j10) {
        C2858i c2858i = this.f41777e;
        if (c2858i.y()) {
            return 0;
        }
        boolean z5 = c2858i.f41799y;
        d0 d0Var = this.f41774b;
        int v10 = d0Var.v(j10, z5);
        AbstractC2850a abstractC2850a = c2858i.f41796v;
        if (abstractC2850a != null) {
            v10 = Math.min(v10, abstractC2850a.d(this.f41775c + 1) - d0Var.t());
        }
        d0Var.H(v10);
        if (v10 > 0) {
            b();
        }
        return v10;
    }

    @Override // c3.e0
    public final int n(io.sentry.internal.debugmeta.b bVar, H2.f fVar, int i10) {
        C2858i c2858i = this.f41777e;
        if (c2858i.y()) {
            return -3;
        }
        AbstractC2850a abstractC2850a = c2858i.f41796v;
        d0 d0Var = this.f41774b;
        if (abstractC2850a != null && abstractC2850a.d(this.f41775c + 1) <= d0Var.t()) {
            return -3;
        }
        b();
        return d0Var.C(bVar, fVar, i10, c2858i.f41799y);
    }
}
