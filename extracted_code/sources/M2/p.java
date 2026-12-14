package M2;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;
import kd.AbstractC4033a;
import vi.C5066c;

/* loaded from: classes3.dex */
public final class p extends n {

    /* renamed from: j, reason: collision with root package name */
    public final C5066c f10122j;

    /* renamed from: k, reason: collision with root package name */
    public final C5066c f10123k;

    /* renamed from: l, reason: collision with root package name */
    public final long f10124l;

    public p(j jVar, long j10, long j11, long j12, long j13, long j14, List list, long j15, C5066c c5066c, C5066c c5066c2, long j16, long j17) {
        super(jVar, j10, j11, j12, j14, list, j15, j16, j17);
        this.f10122j = c5066c;
        this.f10123k = c5066c2;
        this.f10124l = j13;
    }

    @Override // M2.s
    public final j a(m mVar) {
        C5066c c5066c = this.f10122j;
        if (c5066c == null) {
            return this.f10129a;
        }
        androidx.media3.common.b bVar = mVar.f10110a;
        return new j(c5066c.w(bVar.f21797a, 0L, bVar.f21806j, 0L), 0L, -1L);
    }

    @Override // M2.n
    public final long d(long j10) {
        if (this.f10117f != null) {
            return r0.size();
        }
        long j11 = this.f10124l;
        if (j11 != -1) {
            return (j11 - this.f10115d) + 1;
        }
        if (j10 == -9223372036854775807L) {
            return -1L;
        }
        BigInteger multiply = BigInteger.valueOf(j10).multiply(BigInteger.valueOf(this.f10130b));
        BigInteger multiply2 = BigInteger.valueOf(this.f10116e).multiply(BigInteger.valueOf(1000000L));
        RoundingMode roundingMode = RoundingMode.CEILING;
        int i10 = AbstractC4033a.f50649a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // M2.n
    public final j h(k kVar, long j10) {
        long j11 = this.f10115d;
        List list = this.f10117f;
        long j12 = list != null ? ((q) list.get((int) (j10 - j11))).f10125a : (j10 - j11) * this.f10116e;
        androidx.media3.common.b bVar = kVar.f10110a;
        return new j(this.f10123k.w(bVar.f21797a, j10, bVar.f21806j, j12), 0L, -1L);
    }
}
