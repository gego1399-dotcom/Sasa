package M2;

import C2.P;
import java.math.RoundingMode;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class n extends s {

    /* renamed from: d, reason: collision with root package name */
    public final long f10115d;

    /* renamed from: e, reason: collision with root package name */
    public final long f10116e;

    /* renamed from: f, reason: collision with root package name */
    public final List f10117f;

    /* renamed from: g, reason: collision with root package name */
    public final long f10118g;

    /* renamed from: h, reason: collision with root package name */
    public final long f10119h;

    /* renamed from: i, reason: collision with root package name */
    public final long f10120i;

    public n(j jVar, long j10, long j11, long j12, long j13, List list, long j14, long j15, long j16) {
        super(jVar, j10, j11);
        this.f10115d = j12;
        this.f10116e = j13;
        this.f10117f = list;
        this.f10120i = j14;
        this.f10118g = j15;
        this.f10119h = j16;
    }

    public final long b(long j10, long j11) {
        long d7 = d(j10);
        return d7 != -1 ? d7 : (int) (f((j11 - this.f10119h) + this.f10120i, j10) - c(j10, j11));
    }

    public final long c(long j10, long j11) {
        long d7 = d(j10);
        long j12 = this.f10115d;
        if (d7 == -1) {
            long j13 = this.f10118g;
            if (j13 != -9223372036854775807L) {
                return Math.max(j12, f((j11 - this.f10119h) - j13, j10));
            }
        }
        return j12;
    }

    public abstract long d(long j10);

    public final long e(long j10, long j11) {
        long j12 = this.f10130b;
        long j13 = this.f10115d;
        List list = this.f10117f;
        if (list != null) {
            return (((q) list.get((int) (j10 - j13))).f10126b * 1000000) / j12;
        }
        long d7 = d(j11);
        return (d7 == -1 || j10 != (j13 + d7) - 1) ? (this.f10116e * 1000000) / j12 : j11 - g(j10);
    }

    public final long f(long j10, long j11) {
        long d7 = d(j11);
        long j12 = this.f10115d;
        if (d7 != 0) {
            if (this.f10117f != null) {
                long j13 = (d7 + j12) - 1;
                long j14 = j12;
                while (j14 <= j13) {
                    long j15 = ((j13 - j14) / 2) + j14;
                    long g8 = g(j15);
                    if (g8 < j10) {
                        j14 = j15 + 1;
                    } else {
                        if (g8 <= j10) {
                            return j15;
                        }
                        j13 = j15 - 1;
                    }
                }
                return j14 == j12 ? j14 : j13;
            }
            long j16 = (j10 / ((this.f10116e * 1000000) / this.f10130b)) + j12;
            if (j16 >= j12) {
                return d7 == -1 ? j16 : Math.min(j16, (j12 + d7) - 1);
            }
        }
        return j12;
    }

    public final long g(long j10) {
        long j11 = this.f10115d;
        List list = this.f10117f;
        long j12 = list != null ? ((q) list.get((int) (j10 - j11))).f10125a - this.f10131c : (j10 - j11) * this.f10116e;
        String str = P.f2293a;
        return P.Z(j12, 1000000L, this.f10130b, RoundingMode.DOWN);
    }

    public abstract j h(k kVar, long j10);

    public boolean i() {
        return this.f10117f != null;
    }
}
