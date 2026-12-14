package c3;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import z2.C5373B;
import z2.C5377c;
import z2.C5391q;
import z2.C5393t;
import z2.C5394u;
import z2.C5395v;
import z2.C5396w;
import z2.C5398y;

/* loaded from: classes.dex */
public final class i0 extends z2.Q {
    public static final Object n = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final long f23457b;

    /* renamed from: c, reason: collision with root package name */
    public final long f23458c;

    /* renamed from: d, reason: collision with root package name */
    public final long f23459d;

    /* renamed from: e, reason: collision with root package name */
    public final long f23460e;

    /* renamed from: f, reason: collision with root package name */
    public final long f23461f;

    /* renamed from: g, reason: collision with root package name */
    public final long f23462g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f23463h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f23464i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f23465j;

    /* renamed from: k, reason: collision with root package name */
    public final Object f23466k;

    /* renamed from: l, reason: collision with root package name */
    public final C5398y f23467l;
    public final C5394u m;

    static {
        C5391q c5391q = new C5391q();
        hd.F f6 = hd.J.f46228b;
        hd.l0 l0Var = hd.l0.f46302e;
        List list = Collections.EMPTY_LIST;
        hd.l0 l0Var2 = hd.l0.f46302e;
        C5393t c5393t = new C5393t();
        C5396w c5396w = C5396w.f58970a;
        Uri uri = Uri.EMPTY;
        if (uri != null) {
            new C5395v(uri, null, null, list, null, l0Var2, -9223372036854775807L);
        }
        c5391q.a();
        c5393t.a();
        C5373B c5373b = C5373B.f58735B;
    }

    public i0(long j10, boolean z5, boolean z6, C5398y c5398y) {
        this(j10, j10, 0L, 0L, z5, false, z6, null, c5398y);
    }

    @Override // z2.Q
    public final int b(Object obj) {
        return n.equals(obj) ? 0 : -1;
    }

    @Override // z2.Q
    public final z2.O f(int i10, z2.O o3, boolean z5) {
        P4.y.n(i10, 1);
        Object obj = z5 ? n : null;
        long j10 = -this.f23461f;
        o3.getClass();
        o3.h(null, obj, 0, this.f23459d, j10, C5377c.f58872c, false);
        return o3;
    }

    @Override // z2.Q
    public final int h() {
        return 1;
    }

    @Override // z2.Q
    public final Object l(int i10) {
        P4.y.n(i10, 1);
        return n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        if (r1 > r3) goto L10;
     */
    @Override // z2.Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final z2.P m(int r23, z2.P r24, long r25) {
        /*
            r22 = this;
            r0 = r22
            r1 = 1
            r2 = r23
            P4.y.n(r2, r1)
            long r1 = r0.f23462g
            boolean r13 = r0.f23464i
            if (r13 == 0) goto L2c
            boolean r3 = r0.f23465j
            if (r3 != 0) goto L2c
            r3 = 0
            int r3 = (r25 > r3 ? 1 : (r25 == r3 ? 0 : -1))
            if (r3 == 0) goto L2c
            long r3 = r0.f23460e
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L25
        L23:
            r15 = r5
            goto L2d
        L25:
            long r1 = r1 + r25
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L2c
            goto L23
        L2c:
            r15 = r1
        L2d:
            java.lang.Object r1 = z2.P.f58790q
            r19 = 0
            long r1 = r0.f23461f
            z2.y r4 = r0.f23467l
            java.lang.Object r5 = r0.f23466k
            long r6 = r0.f23457b
            long r8 = r0.f23458c
            boolean r12 = r0.f23463h
            z2.u r14 = r0.m
            long r10 = r0.f23460e
            r3 = r24
            r20 = r1
            r17 = r10
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.b(r4, r5, r6, r8, r10, r12, r13, r14, r15, r17, r19, r20)
            return r24
        */
        throw new UnsupportedOperationException("Method not decompiled: c3.i0.m(int, z2.P, long):z2.P");
    }

    @Override // z2.Q
    public final int o() {
        return 1;
    }

    public i0(long j10, long j11, long j12, long j13, boolean z5, boolean z6, boolean z10, Object obj, C5398y c5398y) {
        this(-9223372036854775807L, -9223372036854775807L, j10, j11, j12, j13, z5, z6, false, obj, c5398y, z10 ? c5398y.f58973c : null);
    }

    public i0(long j10, long j11, long j12, long j13, long j14, long j15, boolean z5, boolean z6, boolean z10, Object obj, C5398y c5398y, C5394u c5394u) {
        this.f23457b = j10;
        this.f23458c = j11;
        this.f23459d = j12;
        this.f23460e = j13;
        this.f23461f = j14;
        this.f23462g = j15;
        this.f23463h = z5;
        this.f23464i = z6;
        this.f23465j = z10;
        this.f23466k = obj;
        c5398y.getClass();
        this.f23467l = c5398y;
        this.m = c5394u;
    }
}
