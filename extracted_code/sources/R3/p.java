package R3;

import C2.C0210c;
import C2.P;

/* loaded from: classes3.dex */
public final class p implements h {

    /* renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.internal.i f13622a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f13623b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f13624c;

    /* renamed from: g, reason: collision with root package name */
    public long f13628g;

    /* renamed from: i, reason: collision with root package name */
    public String f13630i;

    /* renamed from: j, reason: collision with root package name */
    public k3.F f13631j;

    /* renamed from: k, reason: collision with root package name */
    public o f13632k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f13633l;
    public boolean n;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f13629h = new boolean[3];

    /* renamed from: d, reason: collision with root package name */
    public final v f13625d = new v(7);

    /* renamed from: e, reason: collision with root package name */
    public final v f13626e = new v(8);

    /* renamed from: f, reason: collision with root package name */
    public final v f13627f = new v(6);
    public long m = -9223372036854775807L;

    /* renamed from: o, reason: collision with root package name */
    public final C2.y f13634o = new C2.y();

    public p(com.google.android.gms.auth.api.signin.internal.i iVar, boolean z5, boolean z6) {
        this.f13622a = iVar;
        this.f13623b = z5;
        this.f13624c = z6;
    }

    @Override // R3.h
    public final void a(C2.y yVar) {
        int i10;
        this.f13631j.getClass();
        String str = P.f2293a;
        int i11 = yVar.f2400b;
        int i12 = yVar.f2401c;
        byte[] bArr = yVar.f2399a;
        this.f13628g += yVar.a();
        this.f13631j.c(yVar.a(), yVar);
        while (true) {
            int b7 = D2.r.b(bArr, i11, i12, this.f13629h);
            if (b7 == i12) {
                g(i11, i12, bArr);
                return;
            }
            int i13 = bArr[b7 + 3] & 31;
            if (b7 <= 0 || bArr[b7 - 1] != 0) {
                i10 = 3;
            } else {
                b7--;
                i10 = 4;
            }
            int i14 = b7 - i11;
            if (i14 > 0) {
                g(i11, b7, bArr);
            }
            int i15 = i12 - b7;
            long j10 = this.f13628g - i15;
            b(i15, i14 < 0 ? -i14 : 0, j10, this.m);
            h(i13, j10, this.m);
            i11 = b7 + i10;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0194, code lost:
    
        if (r3.f13600j == r4.f13600j) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x019e, code lost:
    
        if (r9 != 0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x01b0, code lost:
    
        if (r3.n == r4.n) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01c1, code lost:
    
        if (r3.f13604p == r4.f13604p) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01cf, code lost:
    
        if (r3.f13602l == r4.f13602l) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x022a, code lost:
    
        if (r3 == 1) goto L96;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x021e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(int r23, int r24, long r25, long r27) {
        /*
            Method dump skipped, instructions count: 572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R3.p.b(int, int, long, long):void");
    }

    @Override // R3.h
    public final void c() {
        this.f13628g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        D2.r.a(this.f13629h);
        this.f13625d.c();
        this.f13626e.c();
        this.f13627f.c();
        ((C0210c) this.f13622a.f28679d).b(0);
        o oVar = this.f13632k;
        if (oVar != null) {
            oVar.f13615k = false;
            oVar.f13617o = false;
            n nVar = oVar.n;
            nVar.f13592b = false;
            nVar.f13591a = false;
        }
    }

    @Override // R3.h
    public final void d(boolean z5) {
        this.f13631j.getClass();
        String str = P.f2293a;
        if (z5) {
            ((C0210c) this.f13622a.f28679d).b(0);
            b(0, 0, this.f13628g, this.m);
            h(9, this.f13628g, this.m);
            b(0, 0, this.f13628g, this.m);
        }
    }

    @Override // R3.h
    public final void e(k3.p pVar, F f6) {
        f6.a();
        f6.d();
        this.f13630i = f6.f13472e;
        f6.d();
        k3.F B10 = pVar.B(f6.f13471d, 2);
        this.f13631j = B10;
        this.f13632k = new o(B10, this.f13623b, this.f13624c);
        this.f13622a.u(pVar, f6);
    }

    @Override // R3.h
    public final void f(int i10, long j10) {
        this.m = j10;
        this.n = ((i10 & 2) != 0) | this.n;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(int r17, int r18, byte[] r19) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R3.p.g(int, int, byte[]):void");
    }

    public final void h(int i10, long j10, long j11) {
        if (!this.f13633l || this.f13632k.f13607c) {
            this.f13625d.d(i10);
            this.f13626e.d(i10);
        }
        this.f13627f.d(i10);
        o oVar = this.f13632k;
        boolean z5 = this.n;
        oVar.f13613i = i10;
        oVar.f13616l = j11;
        oVar.f13614j = j10;
        oVar.f13621s = z5;
        if (!oVar.f13606b || i10 != 1) {
            if (!oVar.f13607c) {
                return;
            }
            if (i10 != 5 && i10 != 1 && i10 != 2) {
                return;
            }
        }
        n nVar = oVar.m;
        oVar.m = oVar.n;
        oVar.n = nVar;
        nVar.f13592b = false;
        nVar.f13591a = false;
        oVar.f13612h = 0;
        oVar.f13615k = true;
    }
}
