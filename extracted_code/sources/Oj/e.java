package Oj;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final d f11472a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static final a f11473b;

    static {
        Integer num = Gj.a.f5781a;
        f11473b = (num == null || num.intValue() >= 34) ? new Pj.a() : new b();
    }

    public abstract int a(int i10);

    public abstract int b();

    public int c(int i10) {
        return d(0, i10);
    }

    public int d(int i10, int i11) {
        int b7;
        int i12;
        int i13;
        if (i11 <= i10) {
            throw new IllegalArgumentException(Vb.c.d(Integer.valueOf(i10), Integer.valueOf(i11)).toString());
        }
        int i14 = i11 - i10;
        if (i14 > 0 || i14 == Integer.MIN_VALUE) {
            if (((-i14) & i14) == i14) {
                i13 = a(31 - Integer.numberOfLeadingZeros(i14));
            } else {
                do {
                    b7 = b() >>> 1;
                    i12 = b7 % i14;
                } while ((i14 - 1) + (b7 - i12) < 0);
                i13 = i12;
            }
            return i10 + i13;
        }
        while (true) {
            int b8 = b();
            if (i10 <= b8 && b8 < i11) {
                return b8;
            }
        }
    }

    public long e() {
        return (b() << 32) + b();
    }

    public long f(long j10, long j11) {
        long e10;
        long j12;
        long j13;
        int b7;
        if (j11 <= j10) {
            throw new IllegalArgumentException(Vb.c.d(Long.valueOf(j10), Long.valueOf(j11)).toString());
        }
        long j14 = j11 - j10;
        if (j14 > 0) {
            if (((-j14) & j14) == j14) {
                int i10 = (int) j14;
                int i11 = (int) (j14 >>> 32);
                if (i10 != 0) {
                    b7 = a(31 - Integer.numberOfLeadingZeros(i10));
                } else if (i11 == 1) {
                    b7 = b();
                } else {
                    j13 = (a(31 - Integer.numberOfLeadingZeros(i11)) << 32) + (b() & 4294967295L);
                }
                j13 = b7 & 4294967295L;
            } else {
                do {
                    e10 = e() >>> 1;
                    j12 = e10 % j14;
                } while ((j14 - 1) + (e10 - j12) < 0);
                j13 = j12;
            }
            return j10 + j13;
        }
        while (true) {
            long e11 = e();
            if (j10 <= e11 && e11 < j11) {
                return e11;
            }
        }
    }
}
