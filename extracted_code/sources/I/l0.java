package I;

import q1.AbstractC4632d;
import q1.C4631c;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class l0 extends AbstractC4836q implements S0.C {

    /* renamed from: o, reason: collision with root package name */
    public float f6836o;

    /* renamed from: p, reason: collision with root package name */
    public float f6837p;

    /* renamed from: q, reason: collision with root package name */
    public float f6838q;

    /* renamed from: r, reason: collision with root package name */
    public float f6839r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f6840s;

    @Override // S0.C
    public final int C(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        long K02 = K0(cVar);
        if (C4631c.f(K02)) {
            return C4631c.h(K02);
        }
        if (!this.f6840s) {
            i10 = AbstractC4632d.f(i10, K02);
        }
        return AbstractC4632d.g(l10.E(i10), K02);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        if (r4 != Integer.MAX_VALUE) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long K0(Q0.O r7) {
        /*
            r6 = this;
            float r0 = r6.f6838q
            boolean r0 = java.lang.Float.isNaN(r0)
            r1 = 2147483647(0x7fffffff, float:NaN)
            r2 = 0
            if (r0 != 0) goto L16
            float r0 = r6.f6838q
            int r0 = r7.F(r0)
            if (r0 >= 0) goto L17
            r0 = r2
            goto L17
        L16:
            r0 = r1
        L17:
            float r3 = r6.f6839r
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L29
            float r3 = r6.f6839r
            int r3 = r7.F(r3)
            if (r3 >= 0) goto L2a
            r3 = r2
            goto L2a
        L29:
            r3 = r1
        L2a:
            float r4 = r6.f6836o
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 != 0) goto L41
            float r4 = r6.f6836o
            int r4 = r7.F(r4)
            if (r4 >= 0) goto L3b
            r4 = r2
        L3b:
            if (r4 <= r0) goto L3e
            r4 = r0
        L3e:
            if (r4 == r1) goto L41
            goto L42
        L41:
            r4 = r2
        L42:
            float r5 = r6.f6837p
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L59
            float r5 = r6.f6837p
            int r7 = r7.F(r5)
            if (r7 >= 0) goto L53
            r7 = r2
        L53:
            if (r7 <= r3) goto L56
            r7 = r3
        L56:
            if (r7 == r1) goto L59
            r2 = r7
        L59:
            long r0 = q1.AbstractC4632d.a(r4, r0, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I.l0.K0(Q0.O):long");
    }

    @Override // S0.C
    public final int W(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        long K02 = K0(cVar);
        if (C4631c.e(K02)) {
            return C4631c.g(K02);
        }
        if (!this.f6840s) {
            i10 = AbstractC4632d.g(i10, K02);
        }
        return AbstractC4632d.f(l10.b(i10), K02);
    }

    @Override // S0.C
    public final Q0.N c(Q0.O o3, Q0.L l10, long j10) {
        int j11;
        int h6;
        int i10;
        int g8;
        long a2;
        long K02 = K0(o3);
        if (this.f6840s) {
            a2 = AbstractC4632d.e(j10, K02);
        } else {
            if (Float.isNaN(this.f6836o)) {
                j11 = C4631c.j(j10);
                int h10 = C4631c.h(K02);
                if (j11 > h10) {
                    j11 = h10;
                }
            } else {
                j11 = C4631c.j(K02);
            }
            if (Float.isNaN(this.f6838q)) {
                h6 = C4631c.h(j10);
                int j12 = C4631c.j(K02);
                if (h6 < j12) {
                    h6 = j12;
                }
            } else {
                h6 = C4631c.h(K02);
            }
            if (Float.isNaN(this.f6837p)) {
                i10 = C4631c.i(j10);
                int g9 = C4631c.g(K02);
                if (i10 > g9) {
                    i10 = g9;
                }
            } else {
                i10 = C4631c.i(K02);
            }
            if (Float.isNaN(this.f6839r)) {
                g8 = C4631c.g(j10);
                int i11 = C4631c.i(K02);
                if (g8 < i11) {
                    g8 = i11;
                }
            } else {
                g8 = C4631c.g(K02);
            }
            a2 = AbstractC4632d.a(j11, h6, i10, g8);
        }
        Q0.b0 L10 = l10.L(a2);
        return o3.Q(L10.f12597a, L10.f12598b, kotlin.collections.t.f50853a, new C0482z(L10, 2));
    }

    @Override // S0.C
    public final int e0(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        long K02 = K0(cVar);
        if (C4631c.e(K02)) {
            return C4631c.g(K02);
        }
        if (!this.f6840s) {
            i10 = AbstractC4632d.g(i10, K02);
        }
        return AbstractC4632d.f(l10.x(i10), K02);
    }

    @Override // S0.C
    public final int r(androidx.compose.ui.node.c cVar, Q0.L l10, int i10) {
        long K02 = K0(cVar);
        if (C4631c.f(K02)) {
            return C4631c.h(K02);
        }
        if (!this.f6840s) {
            i10 = AbstractC4632d.f(i10, K02);
        }
        return AbstractC4632d.g(l10.I(i10), K02);
    }
}
