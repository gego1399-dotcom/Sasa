package q1;

import Rh.C;

/* renamed from: q1.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4632d {
    public static final long a(int i10, int i11, int i12, int i13) {
        if (!((i12 >= 0) & (i11 >= i10) & (i13 >= i12) & (i10 >= 0))) {
            m.a("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return h(i10, i11, i12, i13);
    }

    public static /* synthetic */ long b(int i10, int i11, int i12) {
        if ((i12 & 2) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        if ((i12 & 8) != 0) {
            i11 = Integer.MAX_VALUE;
        }
        return a(0, i10, 0, i11);
    }

    public static final int c(int i10) {
        if (i10 < 8191) {
            return 13;
        }
        if (i10 < 32767) {
            return 15;
        }
        if (i10 < 65535) {
            return 16;
        }
        return i10 < 262143 ? 18 : 255;
    }

    public static final long d(long j10, long j11) {
        int i10 = (int) (j11 >> 32);
        int j12 = C4631c.j(j10);
        int h6 = C4631c.h(j10);
        if (i10 < j12) {
            i10 = j12;
        }
        if (i10 <= h6) {
            h6 = i10;
        }
        int i11 = (int) (j11 & 4294967295L);
        int i12 = C4631c.i(j10);
        int g8 = C4631c.g(j10);
        if (i11 < i12) {
            i11 = i12;
        }
        if (i11 <= g8) {
            g8 = i11;
        }
        return (h6 << 32) | (g8 & 4294967295L);
    }

    public static final long e(long j10, long j11) {
        int j12 = C4631c.j(j10);
        int h6 = C4631c.h(j10);
        int i10 = C4631c.i(j10);
        int g8 = C4631c.g(j10);
        int j13 = C4631c.j(j11);
        if (j13 < j12) {
            j13 = j12;
        }
        if (j13 > h6) {
            j13 = h6;
        }
        int h10 = C4631c.h(j11);
        if (h10 >= j12) {
            j12 = h10;
        }
        if (j12 <= h6) {
            h6 = j12;
        }
        int i11 = C4631c.i(j11);
        if (i11 < i10) {
            i11 = i10;
        }
        if (i11 > g8) {
            i11 = g8;
        }
        int g9 = C4631c.g(j11);
        if (g9 >= i10) {
            i10 = g9;
        }
        if (i10 <= g8) {
            g8 = i10;
        }
        return a(j13, h6, i11, g8);
    }

    public static final int f(int i10, long j10) {
        int i11 = C4631c.i(j10);
        int g8 = C4631c.g(j10);
        if (i10 < i11) {
            i10 = i11;
        }
        return i10 > g8 ? g8 : i10;
    }

    public static final int g(int i10, long j10) {
        int j11 = C4631c.j(j10);
        int h6 = C4631c.h(j10);
        if (i10 < j11) {
            i10 = j11;
        }
        return i10 > h6 ? h6 : i10;
    }

    public static final long h(int i10, int i11, int i12, int i13) {
        int i14 = i13 == Integer.MAX_VALUE ? i12 : i13;
        int c2 = c(i14);
        int i15 = i11 == Integer.MAX_VALUE ? i10 : i11;
        int c4 = c(i15);
        if (c2 + c4 > 31) {
            k(i15, i14);
        }
        int i16 = i11 + 1;
        int i17 = i13 + 1;
        int i18 = c4 - 13;
        return ((i16 & (~(i16 >> 31))) << 33) | ((i18 >> 1) + (i18 & 1)) | (i10 << 2) | (i12 << (c4 + 2)) | ((i17 & (~(i17 >> 31))) << (c4 + 33));
    }

    public static final long i(int i10, int i11, long j10) {
        int j11 = C4631c.j(j10) + i10;
        if (j11 < 0) {
            j11 = 0;
        }
        int h6 = C4631c.h(j10);
        if (h6 != Integer.MAX_VALUE && (h6 = h6 + i10) < 0) {
            h6 = 0;
        }
        int i12 = C4631c.i(j10) + i11;
        if (i12 < 0) {
            i12 = 0;
        }
        int g8 = C4631c.g(j10);
        return a(j11, h6, i12, (g8 == Integer.MAX_VALUE || (g8 = g8 + i11) >= 0) ? g8 : 0);
    }

    public static /* synthetic */ long j(int i10, int i11, int i12, long j10) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return i(i10, i11, j10);
    }

    public static final void k(int i10, int i11) {
        throw new IllegalArgumentException(j0.f.e(i10, i11, "Can't represent a width of ", " and height of ", " in Constraints"));
    }

    public static final Void l(int i10) {
        throw new IllegalArgumentException(C.j(i10, "Can't represent a size of ", " in Constraints"));
    }
}
