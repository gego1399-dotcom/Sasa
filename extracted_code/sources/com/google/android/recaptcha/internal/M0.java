package com.google.android.recaptcha.internal;

/* loaded from: classes3.dex */
public abstract class M0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Bd.a f31842a;

    static {
        A0 y6 = B0.y();
        y6.g(-62135596800L);
        y6.h(0);
        A0 y10 = B0.y();
        y10.g(253402300799L);
        y10.h(999999999);
        A0 y11 = B0.y();
        y11.g(0L);
        y11.h(0);
        f31842a = new Bd.a(9);
        try {
            Class.forName("java.time.Instant").getMethod("now", null);
        } catch (Exception unused) {
        }
        try {
            Class.forName("java.time.Instant").getMethod("getEpochSecond", null);
        } catch (Exception unused2) {
        }
        try {
            Class.forName("java.time.Instant").getMethod("getNano", null);
        } catch (Exception unused3) {
        }
    }

    public static void a(B0 b0) {
        long w6 = b0.w();
        boolean z5 = w6 >= -62135596800L && w6 <= 253402300799L;
        int x10 = b0.x();
        if (!z5 || x10 < 0 || x10 >= 1000000000) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(x10).length() + String.valueOf(w6).length() + 135 + 37);
            A.B.y(sb2, "Timestamp is not valid. See proto definition for valid values. Seconds (", w6, ") must be in range [-62,135,596,800, +253,402,300,799]. Nanos (");
            throw new IllegalArgumentException(Rh.C.k(x10, ") must be in range [0, +999,999,999].", sb2));
        }
    }

    public static B0 b(int i10, long j10) {
        if (j10 < -62135596800L || j10 > 253402300799L) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 117);
            sb2.append("Timestamp is not valid. Input seconds is too large. Seconds (");
            sb2.append(j10);
            sb2.append(") must be in range [-62,135,596,800, +253,402,300,799]. ");
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i10 <= -1000000000 || i10 >= 1000000000) {
            j10 = Math.addExact(j10, i10 / 1000000000);
            i10 %= 1000000000;
        }
        if (i10 < 0) {
            i10 += 1000000000;
            j10 = Math.subtractExact(j10, 1L);
        }
        A0 y6 = B0.y();
        y6.g(j10);
        y6.h(i10);
        B0 b0 = (B0) y6.e();
        a(b0);
        return b0;
    }
}
