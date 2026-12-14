package a0;

import P.y0;
import d1.C2836g;
import d1.C2843n;
import i1.C3645a;
import i1.InterfaceC3651g;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import o1.EnumC4473j;

/* renamed from: a0.K, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1057K {

    /* renamed from: a, reason: collision with root package name */
    public final C2836g f19444a;

    /* renamed from: b, reason: collision with root package name */
    public final long f19445b;

    /* renamed from: c, reason: collision with root package name */
    public final d1.J f19446c;

    /* renamed from: d, reason: collision with root package name */
    public final i1.q f19447d;

    /* renamed from: e, reason: collision with root package name */
    public final b0 f19448e;

    /* renamed from: f, reason: collision with root package name */
    public long f19449f;

    /* renamed from: g, reason: collision with root package name */
    public final C2836g f19450g;

    /* renamed from: h, reason: collision with root package name */
    public final i1.w f19451h;

    /* renamed from: i, reason: collision with root package name */
    public final y0 f19452i;

    public C1057K(i1.w wVar, i1.q qVar, y0 y0Var, b0 b0Var) {
        C2836g c2836g = wVar.f46637a;
        long j10 = wVar.f46638b;
        d1.J j11 = y0Var != null ? y0Var.f11994a : null;
        this.f19444a = c2836g;
        this.f19445b = j10;
        this.f19446c = j11;
        this.f19447d = qVar;
        this.f19448e = b0Var;
        this.f19449f = j10;
        this.f19450g = c2836g;
        this.f19451h = wVar;
        this.f19452i = y0Var;
    }

    public final List a(Function1 function1) {
        if (!d1.L.c(this.f19449f)) {
            return CollectionsKt.listOf(new C3645a("", 0), new i1.v(d1.L.f(this.f19449f), d1.L.f(this.f19449f)));
        }
        InterfaceC3651g interfaceC3651g = (InterfaceC3651g) function1.invoke(this);
        if (interfaceC3651g != null) {
            return kotlin.collections.o.h(interfaceC3651g);
        }
        return null;
    }

    public final Integer b() {
        d1.J j10 = this.f19446c;
        if (j10 == null) {
            return null;
        }
        C2843n c2843n = j10.f41636b;
        int e10 = d1.L.e(this.f19449f);
        i1.q qVar = this.f19447d;
        return Integer.valueOf(qVar.o(c2843n.c(c2843n.d(qVar.r(e10)), true)));
    }

    public final Integer c() {
        d1.J j10 = this.f19446c;
        if (j10 == null) {
            return null;
        }
        int f6 = d1.L.f(this.f19449f);
        i1.q qVar = this.f19447d;
        return Integer.valueOf(qVar.o(j10.f(j10.f41636b.d(qVar.r(f6)))));
    }

    public final Integer d() {
        int length;
        d1.J j10 = this.f19446c;
        if (j10 == null) {
            return null;
        }
        int r5 = r();
        while (true) {
            C2836g c2836g = this.f19444a;
            if (r5 < c2836g.f41673b.length()) {
                int length2 = this.f19450g.f41673b.length() - 1;
                if (r5 <= length2) {
                    length2 = r5;
                }
                long i10 = j10.i(length2);
                int i11 = d1.L.f41646c;
                int i12 = (int) (i10 & 4294967295L);
                if (i12 > r5) {
                    length = this.f19447d.o(i12);
                    break;
                }
                r5++;
            } else {
                length = c2836g.f41673b.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer e() {
        int i10;
        d1.J j10 = this.f19446c;
        if (j10 == null) {
            return null;
        }
        int r5 = r();
        while (true) {
            if (r5 <= 0) {
                i10 = 0;
                break;
            }
            int length = this.f19450g.f41673b.length() - 1;
            if (r5 <= length) {
                length = r5;
            }
            long i11 = j10.i(length);
            int i12 = d1.L.f41646c;
            int i13 = (int) (i11 >> 32);
            if (i13 < r5) {
                i10 = this.f19447d.o(i13);
                break;
            }
            r5--;
        }
        return Integer.valueOf(i10);
    }

    public final boolean f() {
        d1.J j10 = this.f19446c;
        return (j10 != null ? j10.g(r()) : null) != EnumC4473j.f53336b;
    }

    public final int g(d1.J j10, int i10) {
        int r5 = r();
        b0 b0Var = this.f19448e;
        if (b0Var.f19526a == null) {
            b0Var.f19526a = Float.valueOf(j10.c(r5).f58660a);
        }
        C2843n c2843n = j10.f41636b;
        int d7 = c2843n.d(r5) + i10;
        if (d7 < 0) {
            return 0;
        }
        if (d7 >= c2843n.f41694f) {
            return this.f19450g.f41673b.length();
        }
        float b7 = c2843n.b(d7) - 1;
        Float f6 = b0Var.f19526a;
        Intrinsics.checkNotNull(f6);
        float floatValue = f6.floatValue();
        if ((f() && floatValue >= j10.e(d7)) || (!f() && floatValue <= j10.d(d7))) {
            return c2843n.c(d7, true);
        }
        return this.f19447d.o(c2843n.g((Float.floatToRawIntBits(b7) & 4294967295L) | (Float.floatToRawIntBits(f6.floatValue()) << 32)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        if (r9 == null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int h(P.y0 r9, int r10) {
        /*
            r8 = this;
            Q0.w r0 = r9.f11995b
            d1.J r1 = r9.f11994a
            if (r0 == 0) goto L13
            Q0.w r9 = r9.f11996c
            if (r9 == 0) goto L10
            r2 = 1
            z0.c r9 = r9.v(r0, r2)
            goto L11
        L10:
            r9 = 0
        L11:
            if (r9 != 0) goto L15
        L13:
            z0.c r9 = z0.C5365c.f58659e
        L15:
            i1.w r0 = r8.f19451h
            long r2 = r0.f46638b
            int r0 = d1.L.f41646c
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r0 = (int) r2
            i1.q r2 = r8.f19447d
            int r0 = r2.r(r0)
            z0.c r0 = r1.c(r0)
            float r3 = r0.f58660a
            float r0 = r0.f58661b
            long r6 = r9.b()
            long r6 = r6 & r4
            int r9 = (int) r6
            float r9 = java.lang.Float.intBitsToFloat(r9)
            float r10 = (float) r10
            float r9 = r9 * r10
            float r9 = r9 + r0
            int r10 = java.lang.Float.floatToRawIntBits(r3)
            long r6 = (long) r10
            int r9 = java.lang.Float.floatToRawIntBits(r9)
            long r9 = (long) r9
            r0 = 32
            long r6 = r6 << r0
            long r9 = r9 & r4
            long r9 = r9 | r6
            d1.n r0 = r1.f41636b
            int r9 = r0.g(r9)
            int r9 = r2.o(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.C1057K.h(P.y0, int):int");
    }

    public final void i() {
        b0 b0Var = this.f19448e;
        b0Var.f19526a = null;
        C2836g c2836g = this.f19450g;
        if (c2836g.f41673b.length() > 0) {
            if (f()) {
                k();
                return;
            }
            b0Var.f19526a = null;
            if (c2836g.f41673b.length() > 0) {
                String str = c2836g.f41673b;
                long j10 = this.f19449f;
                int i10 = d1.L.f41646c;
                int q5 = P.W.q((int) (j10 & 4294967295L), str);
                if (q5 != -1) {
                    q(q5, q5);
                }
            }
        }
    }

    public final void j() {
        this.f19448e.f19526a = null;
        C2836g c2836g = this.f19450g;
        String str = c2836g.f41673b;
        String str2 = c2836g.f41673b;
        if (str.length() > 0) {
            int r5 = P.W.r(str2, d1.L.e(this.f19449f));
            if (r5 == d1.L.e(this.f19449f) && r5 != str2.length()) {
                r5 = P.W.r(str2, r5 + 1);
            }
            q(r5, r5);
        }
    }

    public final void k() {
        this.f19448e.f19526a = null;
        C2836g c2836g = this.f19450g;
        if (c2836g.f41673b.length() > 0) {
            String str = c2836g.f41673b;
            long j10 = this.f19449f;
            int i10 = d1.L.f41646c;
            int t9 = P.W.t((int) (j10 & 4294967295L), str);
            if (t9 != -1) {
                q(t9, t9);
            }
        }
    }

    public final void l() {
        this.f19448e.f19526a = null;
        C2836g c2836g = this.f19450g;
        String str = c2836g.f41673b;
        String str2 = c2836g.f41673b;
        if (str.length() > 0) {
            int s6 = P.W.s(str2, d1.L.f(this.f19449f));
            if (s6 == d1.L.f(this.f19449f) && s6 != 0) {
                s6 = P.W.s(str2, s6 - 1);
            }
            q(s6, s6);
        }
    }

    public final void m() {
        b0 b0Var = this.f19448e;
        b0Var.f19526a = null;
        C2836g c2836g = this.f19450g;
        if (c2836g.f41673b.length() > 0) {
            if (!f()) {
                k();
                return;
            }
            b0Var.f19526a = null;
            if (c2836g.f41673b.length() > 0) {
                String str = c2836g.f41673b;
                long j10 = this.f19449f;
                int i10 = d1.L.f41646c;
                int q5 = P.W.q((int) (j10 & 4294967295L), str);
                if (q5 != -1) {
                    q(q5, q5);
                }
            }
        }
    }

    public final void n() {
        Integer b7;
        this.f19448e.f19526a = null;
        if (this.f19450g.f41673b.length() <= 0 || (b7 = b()) == null) {
            return;
        }
        int intValue = b7.intValue();
        q(intValue, intValue);
    }

    public final void o() {
        Integer c2;
        this.f19448e.f19526a = null;
        if (this.f19450g.f41673b.length() <= 0 || (c2 = c()) == null) {
            return;
        }
        int intValue = c2.intValue();
        q(intValue, intValue);
    }

    public final void p() {
        if (this.f19450g.f41673b.length() > 0) {
            int i10 = d1.L.f41646c;
            this.f19449f = d1.D.b((int) (this.f19445b >> 32), (int) (this.f19449f & 4294967295L));
        }
    }

    public final void q(int i10, int i11) {
        this.f19449f = d1.D.b(i10, i11);
    }

    public final int r() {
        long j10 = this.f19449f;
        int i10 = d1.L.f41646c;
        return this.f19447d.r((int) (j10 & 4294967295L));
    }
}
