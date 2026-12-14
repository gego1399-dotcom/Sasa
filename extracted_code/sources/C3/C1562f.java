package c3;

import z2.C5377c;

/* renamed from: c3.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1562f extends r {

    /* renamed from: c, reason: collision with root package name */
    public final long f23442c;

    /* renamed from: d, reason: collision with root package name */
    public final long f23443d;

    /* renamed from: e, reason: collision with root package name */
    public final long f23444e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f23445f;

    public C1562f(z2.Q q5, long j10, long j11) {
        super(q5);
        if (j11 != Long.MIN_VALUE && j11 < j10) {
            throw new C1563g(2, j10, j11);
        }
        boolean z5 = false;
        if (q5.h() != 1) {
            throw new C1563g(0);
        }
        z2.P m = q5.m(0, new z2.P(), 0L);
        long max = Math.max(0L, j10);
        if (!m.f58802k && max != 0 && !m.f58799h) {
            throw new C1563g(1);
        }
        long max2 = j11 == Long.MIN_VALUE ? m.m : Math.max(0L, j11);
        long j12 = m.m;
        if (j12 != -9223372036854775807L) {
            max2 = max2 > j12 ? j12 : max2;
            if (max > max2) {
                max = max2;
            }
        }
        this.f23442c = max;
        this.f23443d = max2;
        this.f23444e = max2 != -9223372036854775807L ? max2 - max : -9223372036854775807L;
        if (m.f58800i && (max2 == -9223372036854775807L || (j12 != -9223372036854775807L && max2 == j12))) {
            z5 = true;
        }
        this.f23445f = z5;
    }

    @Override // c3.r, z2.Q
    public final z2.O f(int i10, z2.O o3, boolean z5) {
        this.f23506b.f(0, o3, z5);
        long j10 = o3.f58787e - this.f23442c;
        long j11 = this.f23444e;
        o3.h(o3.f58783a, o3.f58784b, 0, j11 != -9223372036854775807L ? j11 - j10 : -9223372036854775807L, j10, C5377c.f58872c, false);
        return o3;
    }

    @Override // c3.r, z2.Q
    public final z2.P m(int i10, z2.P p10, long j10) {
        this.f23506b.m(0, p10, 0L);
        long j11 = p10.f58805p;
        long j12 = this.f23442c;
        p10.f58805p = j11 + j12;
        p10.m = this.f23444e;
        p10.f58800i = this.f23445f;
        long j13 = p10.f58803l;
        if (j13 != -9223372036854775807L) {
            long max = Math.max(j13, j12);
            p10.f58803l = max;
            long j14 = this.f23443d;
            if (j14 != -9223372036854775807L) {
                max = Math.min(max, j14);
            }
            p10.f58803l = max - j12;
        }
        long e02 = C2.P.e0(j12);
        long j15 = p10.f58796e;
        if (j15 != -9223372036854775807L) {
            p10.f58796e = j15 + e02;
        }
        long j16 = p10.f58797f;
        if (j16 != -9223372036854775807L) {
            p10.f58797f = j16 + e02;
        }
        return p10;
    }
}
