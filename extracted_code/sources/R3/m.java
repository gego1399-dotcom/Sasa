package R3;

import vi.C5066c;

/* loaded from: classes3.dex */
public final class m implements h {

    /* renamed from: l, reason: collision with root package name */
    public static final float[] f13579l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    public final C5066c f13580a;

    /* renamed from: b, reason: collision with root package name */
    public final C2.y f13581b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean[] f13582c = new boolean[4];

    /* renamed from: d, reason: collision with root package name */
    public final k f13583d;

    /* renamed from: e, reason: collision with root package name */
    public final v f13584e;

    /* renamed from: f, reason: collision with root package name */
    public l f13585f;

    /* renamed from: g, reason: collision with root package name */
    public long f13586g;

    /* renamed from: h, reason: collision with root package name */
    public String f13587h;

    /* renamed from: i, reason: collision with root package name */
    public k3.F f13588i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f13589j;

    /* renamed from: k, reason: collision with root package name */
    public long f13590k;

    public m(C5066c c5066c) {
        this.f13580a = c5066c;
        k kVar = new k();
        kVar.f13570e = new byte[128];
        this.f13583d = kVar;
        this.f13590k = -9223372036854775807L;
        this.f13584e = new v(178);
        this.f13581b = new C2.y();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013d  */
    @Override // R3.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(C2.y r20) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R3.m.a(C2.y):void");
    }

    @Override // R3.h
    public final void c() {
        D2.r.a(this.f13582c);
        k kVar = this.f13583d;
        kVar.f13566a = false;
        kVar.f13568c = 0;
        kVar.f13567b = 0;
        l lVar = this.f13585f;
        if (lVar != null) {
            lVar.f13572b = false;
            lVar.f13573c = false;
            lVar.f13574d = false;
            lVar.f13575e = -1;
        }
        v vVar = this.f13584e;
        if (vVar != null) {
            vVar.c();
        }
        this.f13586g = 0L;
        this.f13590k = -9223372036854775807L;
    }

    @Override // R3.h
    public final void d(boolean z5) {
        this.f13585f.getClass();
        if (z5) {
            this.f13585f.b(0, this.f13586g, this.f13589j);
            l lVar = this.f13585f;
            lVar.f13572b = false;
            lVar.f13573c = false;
            lVar.f13574d = false;
            lVar.f13575e = -1;
        }
    }

    @Override // R3.h
    public final void e(k3.p pVar, F f6) {
        f6.a();
        f6.d();
        this.f13587h = f6.f13472e;
        f6.d();
        k3.F B10 = pVar.B(f6.f13471d, 2);
        this.f13588i = B10;
        this.f13585f = new l(B10);
        this.f13580a.z(pVar, f6);
    }

    @Override // R3.h
    public final void f(int i10, long j10) {
        this.f13590k = j10;
    }
}
