package P;

import Q0.InterfaceC0716w;
import z0.C5365c;

/* loaded from: classes3.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    public final d1.J f11994a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC0716w f11995b = null;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC0716w f11996c;

    public y0(d1.J j10, InterfaceC0716w interfaceC0716w) {
        this.f11994a = j10;
        this.f11996c = interfaceC0716w;
    }

    public final long a(long j10) {
        C5365c c5365c;
        InterfaceC0716w interfaceC0716w = this.f11995b;
        C5365c c5365c2 = C5365c.f58659e;
        if (interfaceC0716w != null) {
            if (interfaceC0716w.f()) {
                InterfaceC0716w interfaceC0716w2 = this.f11996c;
                c5365c = interfaceC0716w2 != null ? interfaceC0716w2.v(interfaceC0716w, true) : null;
            } else {
                c5365c = c5365c2;
            }
            if (c5365c != null) {
                c5365c2 = c5365c;
            }
        }
        int i10 = (int) (j10 >> 32);
        float intBitsToFloat = Float.intBitsToFloat(i10);
        float f6 = c5365c2.f58660a;
        if (intBitsToFloat >= f6) {
            float intBitsToFloat2 = Float.intBitsToFloat(i10);
            f6 = c5365c2.f58662c;
            if (intBitsToFloat2 <= f6) {
                f6 = Float.intBitsToFloat(i10);
            }
        }
        int i11 = (int) (j10 & 4294967295L);
        float intBitsToFloat3 = Float.intBitsToFloat(i11);
        float f10 = c5365c2.f58661b;
        if (intBitsToFloat3 >= f10) {
            float intBitsToFloat4 = Float.intBitsToFloat(i11);
            f10 = c5365c2.f58663d;
            if (intBitsToFloat4 <= f10) {
                f10 = Float.intBitsToFloat(i11);
            }
        }
        return (Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(f10) & 4294967295L);
    }

    public final int b(long j10, boolean z5) {
        if (z5) {
            j10 = a(j10);
        }
        return this.f11994a.f41636b.g(d(j10));
    }

    public final boolean c(long j10) {
        long d7 = d(a(j10));
        float intBitsToFloat = Float.intBitsToFloat((int) (4294967295L & d7));
        d1.J j11 = this.f11994a;
        int e10 = j11.f41636b.e(intBitsToFloat);
        int i10 = (int) (d7 >> 32);
        return Float.intBitsToFloat(i10) >= j11.d(e10) && Float.intBitsToFloat(i10) <= j11.e(e10);
    }

    public final long d(long j10) {
        InterfaceC0716w interfaceC0716w;
        InterfaceC0716w interfaceC0716w2 = this.f11995b;
        if (interfaceC0716w2 == null) {
            return j10;
        }
        if (!interfaceC0716w2.f()) {
            interfaceC0716w2 = null;
        }
        if (interfaceC0716w2 == null || (interfaceC0716w = this.f11996c) == null) {
            return j10;
        }
        InterfaceC0716w interfaceC0716w3 = interfaceC0716w.f() ? interfaceC0716w : null;
        return interfaceC0716w3 == null ? j10 : interfaceC0716w2.c(interfaceC0716w3, j10);
    }

    public final long e(long j10) {
        InterfaceC0716w interfaceC0716w;
        InterfaceC0716w interfaceC0716w2 = this.f11995b;
        if (interfaceC0716w2 == null) {
            return j10;
        }
        if (!interfaceC0716w2.f()) {
            interfaceC0716w2 = null;
        }
        if (interfaceC0716w2 == null || (interfaceC0716w = this.f11996c) == null) {
            return j10;
        }
        InterfaceC0716w interfaceC0716w3 = interfaceC0716w.f() ? interfaceC0716w : null;
        return interfaceC0716w3 == null ? j10 : interfaceC0716w3.c(interfaceC0716w2, j10);
    }
}
