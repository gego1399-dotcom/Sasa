package A1;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class d extends ViewGroup.MarginLayoutParams {

    /* renamed from: A, reason: collision with root package name */
    public float f346A;

    /* renamed from: B, reason: collision with root package name */
    public String f347B;

    /* renamed from: C, reason: collision with root package name */
    public int f348C;

    /* renamed from: D, reason: collision with root package name */
    public float f349D;

    /* renamed from: E, reason: collision with root package name */
    public float f350E;

    /* renamed from: F, reason: collision with root package name */
    public int f351F;

    /* renamed from: G, reason: collision with root package name */
    public int f352G;

    /* renamed from: H, reason: collision with root package name */
    public int f353H;

    /* renamed from: I, reason: collision with root package name */
    public int f354I;

    /* renamed from: J, reason: collision with root package name */
    public int f355J;

    /* renamed from: K, reason: collision with root package name */
    public int f356K;

    /* renamed from: L, reason: collision with root package name */
    public int f357L;

    /* renamed from: M, reason: collision with root package name */
    public int f358M;

    /* renamed from: N, reason: collision with root package name */
    public float f359N;

    /* renamed from: O, reason: collision with root package name */
    public float f360O;

    /* renamed from: P, reason: collision with root package name */
    public int f361P;

    /* renamed from: Q, reason: collision with root package name */
    public int f362Q;

    /* renamed from: R, reason: collision with root package name */
    public int f363R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f364S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f365T;

    /* renamed from: U, reason: collision with root package name */
    public String f366U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f367V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f368W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f369X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f370Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f371Z;

    /* renamed from: a, reason: collision with root package name */
    public int f372a;

    /* renamed from: a0, reason: collision with root package name */
    public int f373a0;

    /* renamed from: b, reason: collision with root package name */
    public int f374b;
    public int b0;

    /* renamed from: c, reason: collision with root package name */
    public float f375c;
    public int c0;

    /* renamed from: d, reason: collision with root package name */
    public int f376d;

    /* renamed from: d0, reason: collision with root package name */
    public int f377d0;

    /* renamed from: e, reason: collision with root package name */
    public int f378e;

    /* renamed from: e0, reason: collision with root package name */
    public int f379e0;

    /* renamed from: f, reason: collision with root package name */
    public int f380f;

    /* renamed from: f0, reason: collision with root package name */
    public int f381f0;

    /* renamed from: g, reason: collision with root package name */
    public int f382g;

    /* renamed from: g0, reason: collision with root package name */
    public float f383g0;

    /* renamed from: h, reason: collision with root package name */
    public int f384h;

    /* renamed from: h0, reason: collision with root package name */
    public int f385h0;

    /* renamed from: i, reason: collision with root package name */
    public int f386i;

    /* renamed from: i0, reason: collision with root package name */
    public int f387i0;

    /* renamed from: j, reason: collision with root package name */
    public int f388j;

    /* renamed from: j0, reason: collision with root package name */
    public float f389j0;

    /* renamed from: k, reason: collision with root package name */
    public int f390k;

    /* renamed from: k0, reason: collision with root package name */
    public y1.d f391k0;

    /* renamed from: l, reason: collision with root package name */
    public int f392l;
    public int m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public float f393o;

    /* renamed from: p, reason: collision with root package name */
    public int f394p;

    /* renamed from: q, reason: collision with root package name */
    public int f395q;

    /* renamed from: r, reason: collision with root package name */
    public int f396r;

    /* renamed from: s, reason: collision with root package name */
    public int f397s;

    /* renamed from: t, reason: collision with root package name */
    public int f398t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public int f399v;

    /* renamed from: w, reason: collision with root package name */
    public int f400w;

    /* renamed from: x, reason: collision with root package name */
    public int f401x;

    /* renamed from: y, reason: collision with root package name */
    public int f402y;

    /* renamed from: z, reason: collision with root package name */
    public float f403z;

    public final void a() {
        this.f370Y = false;
        this.f367V = true;
        this.f368W = true;
        int i10 = ((ViewGroup.MarginLayoutParams) this).width;
        if (i10 == -2 && this.f364S) {
            this.f367V = false;
            if (this.f353H == 0) {
                this.f353H = 1;
            }
        }
        int i11 = ((ViewGroup.MarginLayoutParams) this).height;
        if (i11 == -2 && this.f365T) {
            this.f368W = false;
            if (this.f354I == 0) {
                this.f354I = 1;
            }
        }
        if (i10 == 0 || i10 == -1) {
            this.f367V = false;
            if (i10 == 0 && this.f353H == 1) {
                ((ViewGroup.MarginLayoutParams) this).width = -2;
                this.f364S = true;
            }
        }
        if (i11 == 0 || i11 == -1) {
            this.f368W = false;
            if (i11 == 0 && this.f354I == 1) {
                ((ViewGroup.MarginLayoutParams) this).height = -2;
                this.f365T = true;
            }
        }
        if (this.f375c == -1.0f && this.f372a == -1 && this.f374b == -1) {
            return;
        }
        this.f370Y = true;
        this.f367V = true;
        this.f368W = true;
        if (!(this.f391k0 instanceof y1.h)) {
            this.f391k0 = new y1.h();
        }
        ((y1.h) this.f391k0).B(this.f363R);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
    @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void resolveLayoutDirection(int r10) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: A1.d.resolveLayoutDirection(int):void");
    }
}
