package X2;

import C2.P;
import C2.x;
import P4.y;
import W2.C1032i;
import W2.l;
import hd.N;
import jd.C3937e;
import k3.F;
import k3.p;

/* loaded from: classes3.dex */
public final class f implements i {

    /* renamed from: a, reason: collision with root package name */
    public final l f18200a;

    /* renamed from: b, reason: collision with root package name */
    public final int f18201b;

    /* renamed from: c, reason: collision with root package name */
    public F f18202c;

    /* renamed from: d, reason: collision with root package name */
    public long f18203d;

    /* renamed from: e, reason: collision with root package name */
    public int f18204e;

    /* renamed from: f, reason: collision with root package name */
    public int f18205f;

    /* renamed from: g, reason: collision with root package name */
    public long f18206g;

    /* renamed from: h, reason: collision with root package name */
    public long f18207h;

    public f(l lVar) {
        this.f18200a = lVar;
        try {
            this.f18201b = e(lVar.f17376d);
            this.f18203d = -9223372036854775807L;
            this.f18204e = -1;
            this.f18205f = 0;
            this.f18206g = 0L;
            this.f18207h = -9223372036854775807L;
        } catch (z2.F e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static int e(N n) {
        String str = (String) n.get("config");
        int i10 = 0;
        i10 = 0;
        if (str != null && str.length() % 2 == 0) {
            String str2 = P.f2293a;
            byte[] b7 = C3937e.a().g().b(str);
            x xVar = new x(b7.length, b7);
            int i11 = xVar.i(1);
            if (i11 != 0) {
                throw new z2.F(0, j0.f.f(i11, "unsupported audio mux version: "), null, true);
            }
            y.j("Only supports allStreamsSameTimeFraming.", xVar.i(1) == 1);
            int i12 = xVar.i(6);
            y.j("Only suppors one program.", xVar.i(4) == 0);
            y.j("Only suppors one layer.", xVar.i(3) == 0);
            i10 = i12;
        }
        return i10 + 1;
    }

    @Override // X2.i
    public final void a(long j10, long j11) {
        this.f18203d = j10;
        this.f18205f = 0;
        this.f18206g = j11;
    }

    @Override // X2.i
    public final void b(p pVar, int i10) {
        F B10 = pVar.B(i10, 2);
        this.f18202c = B10;
        String str = P.f2293a;
        B10.b(this.f18200a.f17375c);
    }

    @Override // X2.i
    public final void c(C2.y yVar, long j10, int i10, boolean z5) {
        this.f18202c.getClass();
        int a2 = C1032i.a(this.f18204e);
        if (this.f18205f > 0 && a2 < i10) {
            F f6 = this.f18202c;
            f6.getClass();
            f6.d(this.f18207h, 1, this.f18205f, 0, null);
            this.f18205f = 0;
            this.f18207h = -9223372036854775807L;
        }
        for (int i11 = 0; i11 < this.f18201b; i11++) {
            int i12 = 0;
            while (yVar.f2400b < yVar.f2401c) {
                int z6 = yVar.z();
                i12 += z6;
                if (z6 != 255) {
                    break;
                }
            }
            this.f18202c.c(i12, yVar);
            this.f18205f += i12;
        }
        this.f18207h = kc.d.O(this.f18200a.f17374b, this.f18206g, j10, this.f18203d);
        if (z5) {
            F f10 = this.f18202c;
            f10.getClass();
            f10.d(this.f18207h, 1, this.f18205f, 0, null);
            this.f18205f = 0;
            this.f18207h = -9223372036854775807L;
        }
        this.f18204e = i10;
    }

    @Override // X2.i
    public final void d(long j10) {
        y.x(this.f18203d == -9223372036854775807L);
        this.f18203d = j10;
    }
}
