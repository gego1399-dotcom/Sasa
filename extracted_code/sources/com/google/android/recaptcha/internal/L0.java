package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public abstract class L0 {
    static {
        K y6 = L.y();
        y6.g(-315576000000L);
        y6.h(-999999999);
        K y10 = L.y();
        y10.g(315576000000L);
        y10.h(999999999);
        K y11 = L.y();
        y11.g(0L);
        y11.h(0);
    }

    public static void a(L l10) {
        long w6 = l10.w();
        int x10 = l10.x();
        if (w6 >= -315576000000L && w6 <= 315576000000L && x10 >= -999999999 && x10 < 1000000000) {
            if (w6 >= 0 && x10 >= 0) {
                return;
            }
            if (w6 <= 0 && x10 <= 0) {
                return;
            }
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(x10).length() + String.valueOf(w6).length() + 135 + 89);
        A.B.y(sb2, "Duration is not valid. See proto definition for valid values. Seconds (", w6, ") must be in range [-315,576,000,000, +315,576,000,000]. Nanos (");
        throw new IllegalArgumentException(Rh.C.k(x10, ") must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds", sb2));
    }

    public static L b(int i10, long j10) {
        if (i10 <= -1000000000 || i10 >= 1000000000) {
            j10 = Math.addExact(j10, i10 / 1000000000);
            i10 %= 1000000000;
        }
        if (j10 > 0 && i10 < 0) {
            i10 += 1000000000;
            j10--;
        }
        if (j10 < 0 && i10 > 0) {
            i10 -= 1000000000;
            j10++;
        }
        K y6 = L.y();
        y6.g(j10);
        y6.h(i10);
        L l10 = (L) y6.e();
        a(l10);
        return l10;
    }
}
