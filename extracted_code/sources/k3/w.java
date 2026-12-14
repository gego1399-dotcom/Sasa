package k3;

import C2.C0224q;
import C2.P;

/* loaded from: classes3.dex */
public final class w implements y {

    /* renamed from: a, reason: collision with root package name */
    public final C0224q f50519a;

    /* renamed from: b, reason: collision with root package name */
    public final C0224q f50520b;

    /* renamed from: c, reason: collision with root package name */
    public long f50521c;

    public w(long j10, long[] jArr, long[] jArr2) {
        P4.y.k(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            this.f50519a = new C0224q(length);
            this.f50520b = new C0224q(length);
        } else {
            int i10 = length + 1;
            C0224q c0224q = new C0224q(i10);
            this.f50519a = c0224q;
            C0224q c0224q2 = new C0224q(i10);
            this.f50520b = c0224q2;
            c0224q.a(0L);
            c0224q2.a(0L);
        }
        this.f50519a.b(jArr);
        this.f50520b.b(jArr2);
        this.f50521c = j10;
    }

    public final long a(long j10) {
        C0224q c0224q = this.f50520b;
        if (c0224q.f2369b == 0) {
            return -9223372036854775807L;
        }
        return c0224q.d(P.c(this.f50519a, j10));
    }

    @Override // k3.y
    public final x c(long j10) {
        C0224q c0224q = this.f50520b;
        if (c0224q.f2369b == 0) {
            z zVar = z.f50524c;
            return new x(zVar, zVar);
        }
        int c2 = P.c(c0224q, j10);
        long d7 = c0224q.d(c2);
        C0224q c0224q2 = this.f50519a;
        z zVar2 = new z(d7, c0224q2.d(c2));
        if (d7 == j10 || c2 == c0224q.f2369b - 1) {
            return new x(zVar2, zVar2);
        }
        int i10 = c2 + 1;
        return new x(zVar2, new z(c0224q.d(i10), c0224q2.d(i10)));
    }

    @Override // k3.y
    public final boolean e() {
        return this.f50520b.f2369b > 0;
    }

    @Override // k3.y
    public final long g() {
        return this.f50521c;
    }

    public final void h(long j10, long j11) {
        C0224q c0224q = this.f50520b;
        int i10 = c0224q.f2369b;
        C0224q c0224q2 = this.f50519a;
        if (i10 == 0 && j10 > 0) {
            c0224q2.a(0L);
            c0224q.a(0L);
        }
        c0224q2.a(j11);
        c0224q.a(j10);
    }

    public final boolean i(long j10) {
        C0224q c0224q = this.f50520b;
        int i10 = c0224q.f2369b;
        return i10 != 0 && j10 - c0224q.d(i10 - 1) < 100000;
    }

    public final void j(long j10) {
        this.f50521c = j10;
    }
}
