package R3;

import vi.C5066c;

/* loaded from: classes3.dex */
public final class j implements h {

    /* renamed from: r, reason: collision with root package name */
    public static final double[] f13549r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: a, reason: collision with root package name */
    public String f13550a;

    /* renamed from: b, reason: collision with root package name */
    public k3.F f13551b;

    /* renamed from: c, reason: collision with root package name */
    public final C5066c f13552c;

    /* renamed from: d, reason: collision with root package name */
    public final String f13553d;

    /* renamed from: e, reason: collision with root package name */
    public final C2.y f13554e;

    /* renamed from: f, reason: collision with root package name */
    public final v f13555f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f13556g;

    /* renamed from: h, reason: collision with root package name */
    public final i f13557h;

    /* renamed from: i, reason: collision with root package name */
    public long f13558i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f13559j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f13560k;

    /* renamed from: l, reason: collision with root package name */
    public long f13561l;
    public long m;
    public long n;

    /* renamed from: o, reason: collision with root package name */
    public long f13562o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f13563p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f13564q;

    public j() {
        this(null, "video/mp2p");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01e5  */
    @Override // R3.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(C2.y r23) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R3.j.a(C2.y):void");
    }

    @Override // R3.h
    public final void c() {
        D2.r.a(this.f13556g);
        i iVar = this.f13557h;
        iVar.f13545a = false;
        iVar.f13546b = 0;
        iVar.f13547c = 0;
        v vVar = this.f13555f;
        if (vVar != null) {
            vVar.c();
        }
        this.f13558i = 0L;
        this.f13559j = false;
        this.m = -9223372036854775807L;
        this.f13562o = -9223372036854775807L;
    }

    @Override // R3.h
    public final void d(boolean z5) {
        this.f13551b.getClass();
        if (z5) {
            boolean z6 = this.f13563p;
            this.f13551b.d(this.f13562o, z6 ? 1 : 0, (int) (this.f13558i - this.n), 0, null);
        }
    }

    @Override // R3.h
    public final void e(k3.p pVar, F f6) {
        f6.a();
        f6.d();
        this.f13550a = f6.f13472e;
        f6.d();
        this.f13551b = pVar.B(f6.f13471d, 2);
        C5066c c5066c = this.f13552c;
        if (c5066c != null) {
            c5066c.z(pVar, f6);
        }
    }

    @Override // R3.h
    public final void f(int i10, long j10) {
        this.m = j10;
    }

    public j(C5066c c5066c, String str) {
        this.f13552c = c5066c;
        this.f13553d = str;
        this.f13556g = new boolean[4];
        i iVar = new i();
        iVar.f13548d = new byte[128];
        this.f13557h = iVar;
        if (c5066c != null) {
            this.f13555f = new v(178);
            this.f13554e = new C2.y();
        } else {
            this.f13555f = null;
            this.f13554e = null;
        }
        this.m = -9223372036854775807L;
        this.f13562o = -9223372036854775807L;
    }
}
