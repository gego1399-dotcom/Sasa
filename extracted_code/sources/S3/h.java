package S3;

import C2.P;
import java.math.RoundingMode;
import k3.x;
import k3.y;
import k3.z;

/* loaded from: classes3.dex */
public final class h implements y {

    /* renamed from: a, reason: collision with root package name */
    public final e f14993a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14994b;

    /* renamed from: c, reason: collision with root package name */
    public final long f14995c;

    /* renamed from: d, reason: collision with root package name */
    public final long f14996d;

    /* renamed from: e, reason: collision with root package name */
    public final long f14997e;

    public h(e eVar, int i10, long j10, long j11) {
        this.f14993a = eVar;
        this.f14994b = i10;
        this.f14995c = j10;
        long j12 = (j11 - j10) / eVar.f14986d;
        this.f14996d = j12;
        this.f14997e = h(j12);
    }

    @Override // k3.y
    public final x c(long j10) {
        e eVar = this.f14993a;
        long j11 = this.f14996d;
        long k10 = P.k((eVar.f14985c * j10) / (this.f14994b * 1000000), 0L, j11 - 1);
        long j12 = this.f14995c;
        long h6 = h(k10);
        z zVar = new z(h6, (eVar.f14986d * k10) + j12);
        if (h6 >= j10 || k10 == j11 - 1) {
            return new x(zVar, zVar);
        }
        long j13 = k10 + 1;
        return new x(zVar, new z(h(j13), (eVar.f14986d * j13) + j12));
    }

    @Override // k3.y
    public final boolean e() {
        return true;
    }

    @Override // k3.y
    public final long g() {
        return this.f14997e;
    }

    public final long h(long j10) {
        long j11 = j10 * this.f14994b;
        long j12 = this.f14993a.f14985c;
        String str = P.f2293a;
        return P.Z(j11, 1000000L, j12, RoundingMode.DOWN);
    }
}
