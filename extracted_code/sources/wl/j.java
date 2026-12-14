package Wl;

import Vl.C1022m;
import Vl.E;

/* loaded from: classes4.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f18142a = new byte[0];

    /* JADX WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
    
        return -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long a(Vl.E r18, Vl.C1022m r19, int r20, long r21) {
        /*
            r0 = r18
            r2 = r19
            Vl.j r1 = r0.f17114b
            java.lang.String r3 = "bytes"
            kotlin.jvm.internal.Intrinsics.d(r2, r3)
            int r3 = r2.c()
            long r4 = (long) r3
            r3 = 0
            long r6 = (long) r3
            r3 = r20
            long r8 = (long) r3
            Vl.AbstractC1011b.e(r4, r6, r8)
            boolean r4 = r0.f17115c
            if (r4 != 0) goto L80
            r4 = 0
            r7 = r3
        L1f:
            r3 = r4
            r5 = r21
            long r10 = Wl.a.a(r1, r2, r3, r5, r7)
            r4 = r3
            r6 = -1
            int r3 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r3 == 0) goto L2e
            return r10
        L2e:
            long r10 = r1.f17162b
            long r12 = r10 - r8
            r14 = 1
            long r12 = r12 + r14
            int r3 = (r12 > r21 ? 1 : (r12 == r21 ? 0 : -1))
            if (r3 < 0) goto L3c
        L39:
            r16 = r6
            goto L7f
        L3c:
            int r3 = (r10 > r21 ? 1 : (r10 == r21 ? 0 : -1))
            if (r3 >= 0) goto L43
            r16 = r6
            goto L64
        L43:
            long r10 = r10 - r21
            long r10 = r10 + r14
            long r10 = java.lang.Math.max(r14, r10)
            int r3 = (int) r10
            long r10 = r1.f17162b
            long r10 = r10 - r4
            long r10 = r10 + r14
            long r10 = java.lang.Math.min(r8, r10)
            int r10 = (int) r10
            int r10 = r10 + (-1)
            if (r3 > r10) goto L39
        L58:
            long r14 = r1.f17162b
            r16 = r6
            long r6 = (long) r10
            long r14 = r14 - r6
            boolean r6 = r1.h(r14, r2, r10)
            if (r6 == 0) goto L78
        L64:
            Vl.K r3 = r0.f17113a
            r6 = 8192(0x2000, double:4.0474E-320)
            long r6 = r3.J1(r1, r6)
            int r3 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r3 != 0) goto L71
            goto L7f
        L71:
            long r4 = java.lang.Math.max(r4, r12)
            r7 = r20
            goto L1f
        L78:
            if (r10 == r3) goto L7f
            int r10 = r10 + (-1)
            r6 = r16
            goto L58
        L7f:
            return r16
        L80:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "closed"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Wl.j.a(Vl.E, Vl.m, int, long):long");
    }

    public static long b(E e10, C1022m c1022m) {
        return a(e10, c1022m, c1022m.c(), Long.MAX_VALUE);
    }
}
