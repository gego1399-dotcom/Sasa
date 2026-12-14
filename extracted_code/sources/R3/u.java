package R3;

import E3.C0286a;

/* loaded from: classes3.dex */
public final class u implements h {

    /* renamed from: e, reason: collision with root package name */
    public String f13694e;

    /* renamed from: f, reason: collision with root package name */
    public k3.F f13695f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f13698i;

    /* renamed from: k, reason: collision with root package name */
    public int f13700k;

    /* renamed from: l, reason: collision with root package name */
    public int f13701l;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f13702o;

    /* renamed from: s, reason: collision with root package name */
    public int f13706s;
    public boolean u;

    /* renamed from: d, reason: collision with root package name */
    public int f13693d = 0;

    /* renamed from: a, reason: collision with root package name */
    public final C2.y f13690a = new C2.y(2, new byte[15]);

    /* renamed from: b, reason: collision with root package name */
    public final C2.x f13691b = new C2.x();

    /* renamed from: c, reason: collision with root package name */
    public final C2.y f13692c = new C2.y();

    /* renamed from: p, reason: collision with root package name */
    public final C0286a f13703p = new C0286a();

    /* renamed from: q, reason: collision with root package name */
    public int f13704q = -2147483647;

    /* renamed from: r, reason: collision with root package name */
    public int f13705r = -1;

    /* renamed from: t, reason: collision with root package name */
    public long f13707t = -1;

    /* renamed from: j, reason: collision with root package name */
    public boolean f13699j = true;
    public boolean m = true;

    /* renamed from: g, reason: collision with root package name */
    public double f13696g = -9.223372036854776E18d;

    /* renamed from: h, reason: collision with root package name */
    public double f13697h = -9.223372036854776E18d;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0483 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x046a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x041d  */
    @Override // R3.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(C2.y r24) {
        /*
            Method dump skipped, instructions count: 1374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R3.u.a(C2.y):void");
    }

    @Override // R3.h
    public final void c() {
        this.f13693d = 0;
        this.f13701l = 0;
        this.f13690a.J(2);
        this.n = 0;
        this.f13702o = 0;
        this.f13704q = -2147483647;
        this.f13705r = -1;
        this.f13706s = 0;
        this.f13707t = -1L;
        this.u = false;
        this.f13698i = false;
        this.m = true;
        this.f13699j = true;
        this.f13696g = -9.223372036854776E18d;
        this.f13697h = -9.223372036854776E18d;
    }

    @Override // R3.h
    public final void d(boolean z5) {
    }

    @Override // R3.h
    public final void e(k3.p pVar, F f6) {
        f6.a();
        f6.d();
        this.f13694e = f6.f13472e;
        f6.d();
        this.f13695f = pVar.B(f6.f13471d, 1);
    }

    @Override // R3.h
    public final void f(int i10, long j10) {
        this.f13700k = i10;
        if (!this.f13699j && (this.f13702o != 0 || !this.m)) {
            this.f13698i = true;
        }
        if (j10 != -9223372036854775807L) {
            if (this.f13698i) {
                this.f13697h = j10;
            } else {
                this.f13696g = j10;
            }
        }
    }
}
