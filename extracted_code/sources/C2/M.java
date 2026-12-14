package C2;

import java.math.RoundingMode;

/* loaded from: classes.dex */
public final class M {

    /* renamed from: a, reason: collision with root package name */
    public long f2286a;

    /* renamed from: b, reason: collision with root package name */
    public long f2287b;

    /* renamed from: c, reason: collision with root package name */
    public long f2288c;

    /* renamed from: d, reason: collision with root package name */
    public final ThreadLocal f2289d = new ThreadLocal();

    public M(long j10) {
        f(j10);
    }

    public final synchronized long a(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (!e()) {
                long j11 = this.f2286a;
                if (j11 == 9223372036854775806L) {
                    Long l10 = (Long) this.f2289d.get();
                    l10.getClass();
                    j11 = l10.longValue();
                }
                this.f2287b = j11 - j10;
                notifyAll();
            }
            this.f2288c = j10;
            return j10 + this.f2287b;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized long b(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j11 = this.f2288c;
            if (j11 != -9223372036854775807L) {
                String str = P.f2293a;
                long Z10 = P.Z(j11, 90000L, 1000000L, RoundingMode.DOWN);
                long j12 = (4294967296L + Z10) / 8589934592L;
                long j13 = ((j12 - 1) * 8589934592L) + j10;
                long j14 = (j12 * 8589934592L) + j10;
                j10 = Math.abs(j13 - Z10) < Math.abs(j14 - Z10) ? j13 : j14;
            }
            long j15 = j10;
            String str2 = P.f2293a;
            return a(P.Z(j15, 1000000L, 90000L, RoundingMode.DOWN));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized long c(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j11 = this.f2288c;
            if (j11 != -9223372036854775807L) {
                String str = P.f2293a;
                long Z10 = P.Z(j11, 90000L, 1000000L, RoundingMode.DOWN);
                long j12 = Z10 / 8589934592L;
                long j13 = (j12 * 8589934592L) + j10;
                j10 = j13 >= Z10 ? j13 : ((j12 + 1) * 8589934592L) + j10;
            }
            long j14 = j10;
            String str2 = P.f2293a;
            return a(P.Z(j14, 1000000L, 90000L, RoundingMode.DOWN));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized long d() {
        long j10;
        j10 = this.f2286a;
        if (j10 == Long.MAX_VALUE || j10 == 9223372036854775806L) {
            j10 = -9223372036854775807L;
        }
        return j10;
    }

    public final synchronized boolean e() {
        return this.f2287b != -9223372036854775807L;
    }

    public final synchronized void f(long j10) {
        this.f2286a = j10;
        this.f2287b = j10 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f2288c = -9223372036854775807L;
    }

    public final synchronized void g(long j10, boolean z5) {
        try {
            P4.y.x(this.f2286a == 9223372036854775806L);
            if (e()) {
                return;
            }
            if (z5) {
                this.f2289d.set(Long.valueOf(j10));
            } else {
                while (!e()) {
                    wait();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
