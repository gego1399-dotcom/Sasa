package bl;

import androidx.room.I;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: bl.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1543a implements Comparable {

    /* renamed from: b, reason: collision with root package name */
    public static final io.sentry.util.g f23213b = new io.sentry.util.g(10);

    /* renamed from: c, reason: collision with root package name */
    public static final long f23214c = za.f.D(4611686018427387903L);

    /* renamed from: d, reason: collision with root package name */
    public static final long f23215d = za.f.D(-4611686018427387903L);

    /* renamed from: e, reason: collision with root package name */
    public static final long f23216e = 9223372036854759646L;

    /* renamed from: a, reason: collision with root package name */
    public final long f23217a;

    public static final long a(long j10, long j11) {
        long j12 = 1000000;
        long j13 = j11 / j12;
        long u = za.f.u(j10, j13);
        if (-4611686018426L > u || u >= 4611686018427L) {
            return za.f.D(u);
        }
        long j14 = ((u * j12) + (j11 - (j13 * j12))) << 1;
        int i10 = b.f23218a;
        return j14;
    }

    public static final void b(StringBuilder sb2, int i10, int i11, int i12, String str, boolean z5) {
        sb2.append(i10);
        if (i11 != 0) {
            sb2.append('.');
            String M1 = StringsKt.M1(i12, String.valueOf(i11));
            int i13 = -1;
            int length = M1.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i14 = length - 1;
                    if (M1.charAt(length) != '0') {
                        i13 = length;
                        break;
                    } else if (i14 < 0) {
                        break;
                    } else {
                        length = i14;
                    }
                }
            }
            int i15 = i13 + 1;
            if (z5 || i15 >= 3) {
                sb2.append((CharSequence) M1, 0, ((i13 + 3) / 3) * 3);
            } else {
                sb2.append((CharSequence) M1, 0, i15);
            }
        }
        sb2.append(str);
    }

    public static int c(long j10, long j11) {
        long j12 = j10 ^ j11;
        if (j12 < 0 || (((int) j12) & 1) == 0) {
            return Intrinsics.f(j10, j11);
        }
        int i10 = (((int) j10) & 1) - (((int) j11) & 1);
        return j10 < 0 ? -i10 : i10;
    }

    public static final long d(long j10) {
        return ((((int) j10) & 1) != 1 || f(j10)) ? h(j10, c.f23221d) : j10 >> 1;
    }

    public static final int e(long j10) {
        if (f(j10)) {
            return 0;
        }
        return (int) ((((int) j10) & 1) == 1 ? ((j10 >> 1) % 1000) * 1000000 : (j10 >> 1) % 1000000000);
    }

    public static final boolean f(long j10) {
        return j10 == f23214c || j10 == f23215d;
    }

    public static final long g(long j10, long j11) {
        int i10 = ((int) j10) & 1;
        if (i10 != (((int) j11) & 1)) {
            return i10 == 1 ? a(j10 >> 1, j11 >> 1) : a(j11 >> 1, j10 >> 1);
        }
        if (i10 == 0) {
            long j12 = (j10 >> 1) + (j11 >> 1);
            if (-4611686018426999999L > j12 || j12 >= 4611686018427000000L) {
                return za.f.D(j12 / 1000000);
            }
            long j13 = j12 << 1;
            int i11 = b.f23218a;
            return j13;
        }
        long u = za.f.u(j10 >> 1, j11 >> 1);
        if (u == 9223372036854759646L) {
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (u == 4611686018427387903L || u == -4611686018427387903L) {
            return za.f.D(u);
        }
        if (-4611686018426L > u || u >= 4611686018427L) {
            return za.f.D(I.V(u, -4611686018427387903L, 4611686018427387903L));
        }
        long j14 = (u * 1000000) << 1;
        int i12 = b.f23218a;
        return j14;
    }

    public static final long h(long j10, c unit) {
        Intrinsics.d(unit, "unit");
        if (j10 == f23214c) {
            return Long.MAX_VALUE;
        }
        if (j10 == f23215d) {
            return Long.MIN_VALUE;
        }
        return A2.k.g(j10 >> 1, (((int) j10) & 1) == 0 ? c.f23219b : c.f23221d, unit);
    }

    public static final long i(long j10) {
        long j11 = ((-(j10 >> 1)) << 1) + (((int) j10) & 1);
        int i10 = b.f23218a;
        return j11;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return c(this.f23217a, ((C1543a) obj).f23217a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1543a) {
            return this.f23217a == ((C1543a) obj).f23217a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f23217a);
    }

    public final String toString() {
        long j10;
        int h6;
        long j11 = this.f23217a;
        if (j11 == 0) {
            return "0s";
        }
        if (j11 == f23214c) {
            return "Infinity";
        }
        if (j11 == f23215d) {
            return "-Infinity";
        }
        int i10 = 0;
        boolean z5 = j11 < 0;
        StringBuilder sb2 = new StringBuilder();
        if (z5) {
            sb2.append('-');
        }
        if (j11 < 0) {
            j11 = i(j11);
        }
        long h10 = h(j11, c.f23225h);
        int h11 = f(j11) ? 0 : (int) (h(j11, c.f23224g) % 24);
        if (f(j11)) {
            j10 = 0;
            h6 = 0;
        } else {
            j10 = 0;
            h6 = (int) (h(j11, c.f23223f) % 60);
        }
        int h12 = f(j11) ? 0 : (int) (h(j11, c.f23222e) % 60);
        int e10 = e(j11);
        boolean z6 = h10 != j10;
        boolean z10 = h11 != 0;
        boolean z11 = h6 != 0;
        boolean z12 = (h12 == 0 && e10 == 0) ? false : true;
        if (z6) {
            sb2.append(h10);
            sb2.append('d');
            i10 = 1;
        }
        if (z10 || (z6 && (z11 || z12))) {
            int i11 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(h11);
            sb2.append('h');
            i10 = i11;
        }
        if (z11 || (z12 && (z10 || z6))) {
            int i12 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(h6);
            sb2.append('m');
            i10 = i12;
        }
        if (z12) {
            int i13 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            if (h12 != 0 || z6 || z10 || z11) {
                b(sb2, h12, e10, 9, "s", false);
            } else if (e10 >= 1000000) {
                b(sb2, e10 / 1000000, e10 % 1000000, 6, "ms", false);
            } else if (e10 >= 1000) {
                b(sb2, e10 / 1000, e10 % 1000, 3, "us", false);
            } else {
                sb2.append(e10);
                sb2.append("ns");
            }
            i10 = i13;
        }
        if (z5 && i10 > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }
}
