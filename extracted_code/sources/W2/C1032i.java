package W2;

import C2.P;
import java.util.Locale;

/* renamed from: W2.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1032i {

    /* renamed from: g, reason: collision with root package name */
    public static final byte[] f17360g = new byte[0];

    /* renamed from: a, reason: collision with root package name */
    public final boolean f17361a;

    /* renamed from: b, reason: collision with root package name */
    public final byte f17362b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17363c;

    /* renamed from: d, reason: collision with root package name */
    public final long f17364d;

    /* renamed from: e, reason: collision with root package name */
    public final int f17365e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f17366f;

    public C1032i(C1031h c1031h) {
        this.f17361a = c1031h.f17354a;
        this.f17362b = c1031h.f17355b;
        this.f17363c = c1031h.f17356c;
        this.f17364d = c1031h.f17357d;
        this.f17365e = c1031h.f17358e;
        this.f17366f = c1031h.f17359f;
    }

    public static int a(int i10) {
        return io.sentry.config.a.O(i10 + 1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1032i.class == obj.getClass()) {
            C1032i c1032i = (C1032i) obj;
            if (this.f17362b == c1032i.f17362b && this.f17363c == c1032i.f17363c && this.f17361a == c1032i.f17361a && this.f17364d == c1032i.f17364d && this.f17365e == c1032i.f17365e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = (((((527 + this.f17362b) * 31) + this.f17363c) * 31) + (this.f17361a ? 1 : 0)) * 31;
        long j10 = this.f17364d;
        return ((i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + this.f17365e;
    }

    public final String toString() {
        Object[] objArr = {Byte.valueOf(this.f17362b), Integer.valueOf(this.f17363c), Long.valueOf(this.f17364d), Integer.valueOf(this.f17365e), Boolean.valueOf(this.f17361a)};
        String str = P.f2293a;
        return String.format(Locale.US, "RtpPacket(payloadType=%d, seq=%d, timestamp=%d, ssrc=%x, marker=%b)", objArr);
    }
}
